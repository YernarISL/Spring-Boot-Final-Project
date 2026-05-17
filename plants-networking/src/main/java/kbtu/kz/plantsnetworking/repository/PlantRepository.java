package kbtu.kz.plantsnetworking.repository;


import kbtu.kz.plantsnetworking.domain.Plant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlantRepository extends JpaRepository<Plant, UUID> {
}
