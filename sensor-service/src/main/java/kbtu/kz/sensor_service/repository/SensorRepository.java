package kbtu.kz.sensor_service.repository;

import kbtu.kz.sensor_service.domain.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SensorRepository extends JpaRepository<Sensor, UUID> {
}
