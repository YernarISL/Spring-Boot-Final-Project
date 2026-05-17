package kbtu.kz.plantsnetworking.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlantEnvironmentDto {
    private double temperature;
    private double windSpeed;
    private int cloudCover;
    private String rainType;
    private double suctionPower;
}
