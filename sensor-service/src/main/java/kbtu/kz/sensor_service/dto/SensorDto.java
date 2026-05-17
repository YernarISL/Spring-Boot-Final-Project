package kbtu.kz.sensor_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class SensorDto {
    private UUID id;
    private double moisture;
    private LocalDateTime lastUpdate;
}
