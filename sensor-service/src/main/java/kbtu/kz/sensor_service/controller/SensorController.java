package kbtu.kz.sensor_service.controller;

import kbtu.kz.sensor_service.domain.Sensor;
import kbtu.kz.sensor_service.dto.SensorDto;
import kbtu.kz.sensor_service.mapper.SensorMapper;
import kbtu.kz.sensor_service.service.SensorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/sensors")
public class SensorController {
    private final SensorService sensorService;
    private final SensorMapper sensorMapper;

    public SensorController(SensorService sensorService, SensorMapper sensorMapper) {
        this.sensorService = sensorService;
        this.sensorMapper = sensorMapper;
    }

    @PatchMapping("/{plantId}/calculate-loss")
    public ResponseEntity<Void> processDrying(
            @PathVariable UUID plantId,
            @RequestParam double temp,
            @RequestParam double windSpeed,
            @RequestParam int clouds,
            @RequestParam String rainType,
            @RequestParam double suctionPower
    ) {
        sensorService.drySinglePlant(plantId, temp, windSpeed, clouds, rainType, suctionPower);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{plantId}")
    public SensorDto getSensorData(@PathVariable UUID plantId) {
        Sensor sensor = sensorService.getSensorData(plantId);
        return sensorMapper.toSensorDto(sensor);
    }


}
