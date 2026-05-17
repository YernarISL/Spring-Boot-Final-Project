package kbtu.kz.sensor_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
