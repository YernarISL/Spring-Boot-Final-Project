package kbtu.kz.plantsnetworking.controller;

import kbtu.kz.plantsnetworking.client.SensorClient;
import kbtu.kz.plantsnetworking.domain.Plant;
import kbtu.kz.plantsnetworking.dto.PlantEnvironmentDto;
import kbtu.kz.plantsnetworking.dto.WeatherResponse;
import kbtu.kz.plantsnetworking.repository.PlantRepository;
import kbtu.kz.plantsnetworking.service.PlantService;
import kbtu.kz.plantsnetworking.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.Map;

@RestController
@RequestMapping("/plants")
public class PlantController {
    private final PlantRepository plantRepository;
    private final PlantService plantService;
    private final SensorClient sensorClient;
    private final WeatherService weatherService;

    public PlantController(final PlantRepository plantRepository, final SensorClient sensorClient, WeatherService weatherService, PlantService plantService) {
        this.plantRepository = plantRepository;
        this.sensorClient = sensorClient;
        this.weatherService = weatherService;
        this.plantService = plantService;
    }

    @PostMapping("/create")
    public Plant createPlant(@RequestBody Plant plant, Authentication authentication) {
        plant.setUserEmail(authentication.getName());
        return plantRepository.save(plant);
    }

    @PostMapping("/{plantId}/telegram-post")
    public ResponseEntity<Void> triggerTelegramPost(
            @PathVariable UUID plantId,
            @RequestParam String status) {

        plantService.sendTelegramNotification(plantId, status);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPlantStatus(@PathVariable("id") UUID id) {
        Plant plant = plantRepository.findById(id).orElseThrow();

        Map<String, Object> sensorData = sensorClient.getPlantData(id);

        return ResponseEntity.ok(Map.of(
                "id", plant.getId(),
                "name", plant.getName(),
                "description", plant.getDescription(),
                "age", plant.getAge(),
                "type", plant.getType()
        ));
    }

    @GetMapping("/{plantId}/simulation-data")
    public ResponseEntity<PlantEnvironmentDto> getSimulationData(@PathVariable("plantId") UUID plantId) {
        WeatherResponse weather = weatherService.getWeather();
        double suctionPower = plantService.getSuctionPowerByPlantId(plantId);

        PlantEnvironmentDto environmentDto = new PlantEnvironmentDto(
                weather.getCurrent().getTemperature(),
                weather.getCurrent().getWind().getSpeed(),
                weather.getCurrent().getCloudCover(),
                weather.getCurrent().getPrecipitation().getType(),
                suctionPower
        );
        return ResponseEntity.ok(environmentDto);
    }

    @GetMapping("/weather")
    public ResponseEntity<WeatherResponse> getWeather() {
        WeatherResponse weather = weatherService.getWeather();
        return ResponseEntity.ok(weather);
    }

}
