package kbtu.kz.plantsnetworking.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class SensorData {
    private UUID plantId;
    private Integer moisture; // Влажность
    private String status;
}
