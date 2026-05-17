package kbtu.kz.plantsnetworking.service;

import jakarta.persistence.EntityNotFoundException;
import kbtu.kz.plantsnetworking.domain.Post;
import kbtu.kz.plantsnetworking.repository.PlantRepository;
import kbtu.kz.plantsnetworking.domain.Plant;
import kbtu.kz.plantsnetworking.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlantService {
    private final PlantRepository plantRepository;
    private final PostRepository postRepository;

    public double getSuctionPowerByPlantId(UUID plantId) {
        Plant plant = plantRepository.findById(plantId)
                .orElseThrow(() -> new EntityNotFoundException("Plant with id " + plantId + " not found"));

        return plant.getSuctionPower() != null ? plant.getSuctionPower() : 1.0;
    }

    public void sendTelegramNotification(UUID plantId, String status) {
        Plant plant = plantRepository.findById(plantId)
                .orElseThrow(() -> new EntityNotFoundException("Plant with id " + plantId + " not found"));

        String contentText;
        if ("THIRSTY".equals(status)) {
            contentText = String.format("Почва под растением \"%s\" подсыхает. Текущий уровень влажности упал ниже 45%%. Требуется полив.", plant.getName());
        } else if ("CRITICAL".equals(status)) {
            contentText = String.format("Критический уровень! Растение \"%s\" засыхает, влажность ниже 20%%! Срочно полейте его.", plant.getName());
        } else {
            contentText = String.format("Параметры окружения стабильны. Растение \"%s\" чувствует себя хорошо.", plant.getName());
        }

        Post post = Post.builder()
                .plant(plant)
                .content(contentText)
                .build();

        postRepository.save(post);
        System.out.println("Создан пост в БД для растения: " + plant.getName() + " со статусом: " + status);
    }
}
