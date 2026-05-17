package kbtu.kz.plantsnetworking.dto;

import lombok.*;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlantResponse {
    private UUID id;
    private String name;
    private String description;
    private Integer age;
    private String type;
    private UUID userId;
}
