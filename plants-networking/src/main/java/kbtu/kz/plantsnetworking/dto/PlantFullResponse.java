package kbtu.kz.plantsnetworking.dto;

import lombok.*;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlantFullResponse {
    private UUID id;
    private String name;
    private String type;

    private Integer currentMoisture;
    private String healthStatus;

    private String message;
}
