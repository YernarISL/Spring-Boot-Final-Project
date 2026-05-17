package kbtu.kz.plantsnetworking.controller;


import kbtu.kz.plantsnetworking.domain.Post;
import kbtu.kz.plantsnetworking.repository.PostRepository;
import kbtu.kz.plantsnetworking.service.PlantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostRepository postRepository;
    private final PlantService plantService;

    public PostController(PostRepository postRepository, PlantService plantService) {
        this.postRepository = postRepository;
        this.plantService = plantService;
    }

    @PostMapping("/{plantId}")
    public Post createPost(@PathVariable UUID plantId, @RequestBody Post post) {
        return postRepository.save(post);
    }

    @PostMapping("/{plantId}/telegram-post/{status}")
    public ResponseEntity<Void> triggerTelegramPost(
            @PathVariable UUID plantId,
            @PathVariable String status
    ) {
        plantService.sendTelegramNotification(plantId, status);
        return ResponseEntity.ok().build();
    }
}
