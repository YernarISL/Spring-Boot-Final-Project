package kbtu.kz.plantsnetworking.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlantRequest {
    @NotBlank(message = "Имя растения обязательно")
    private String name;

    @NotBlank(message = "Описание не может быть пустым")
    private String description;

    @Min(value = 0, message = "Возраст не может быть отрицательным")
    private Integer age;

    private String type;

    private UUID userId;
}
