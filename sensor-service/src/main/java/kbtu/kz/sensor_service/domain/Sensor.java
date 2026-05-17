package kbtu.kz.sensor_service.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "sensors")
@Getter
@Setter
public class Sensor {
    @Id
    private UUID plantId;

    private Double currentMoisture;
    private LocalDateTime lastUpdate;
}
