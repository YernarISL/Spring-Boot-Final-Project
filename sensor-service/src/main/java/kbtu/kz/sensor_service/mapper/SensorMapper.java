package kbtu.kz.sensor_service.mapper;
import kbtu.kz.sensor_service.domain.Sensor;
import kbtu.kz.sensor_service.dto.SensorDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SensorMapper {
    @Mapping(source = "plantId", target = "id")
    @Mapping(source = "currentMoisture", target = "moisture")
    SensorDto toSensorDto(Sensor sensor);

}
