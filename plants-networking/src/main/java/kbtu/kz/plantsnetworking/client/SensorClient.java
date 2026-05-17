package kbtu.kz.plantsnetworking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
import java.util.UUID;

@FeignClient(name = "sensor-service", url = "http://sensor-service:8080", fallback = SensorFallback.class)
public interface SensorClient {
    @GetMapping("/sensors/{plantId}")
    Map<String, Object> getPlantData(@PathVariable("plantId") UUID plantId);

    @PatchMapping("/sensors/{plantId}/calculate-loss")
    void calculateLoss(
            @PathVariable("plantId") UUID plantId,
            @RequestParam("temp") double temp,
            @RequestParam("windSpeed") double windSpeed,
            @RequestParam("clouds") int clouds,
            @RequestParam("rainType") String rainType,
            @RequestParam("suctionPower") double suctionPower
    );
}

@Component
class SensorFallback implements SensorClient {
    @Override
    public Map<String, Object> getPlantData(UUID plantId) {
        return Map.of("moisture", 0, "status", "Sensor Offline");
    }

    @Override
    public void calculateLoss(UUID plantId, double temp, double windSpeed, int clouds, String rainType, double suctionPower) {

    }
}