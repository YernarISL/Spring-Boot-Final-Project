package kbtu.kz.sensor_service.client;

import kbtu.kz.sensor_service.dto.PlantEnvironmentDto;
import kbtu.kz.sensor_service.dto.SensorDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@FeignClient(name = "plants-networking", url = "http://plants-networking:8080")
public interface PlantNetworkingClient {
    @GetMapping("/plants/${id}")
    SensorDto getPlantById(@PathVariable("id") UUID id);

    @GetMapping("/plants/{plantId}/simulation-data")
    PlantEnvironmentDto getPlantEnvironment(@PathVariable("plantId") UUID plantId);

    @PostMapping("/posts/{plantId}/telegram-post/{status}")
    void triggerTelegramPost(
            @PathVariable("plantId") UUID plantId,
            @PathVariable("status") String status
    );
}
