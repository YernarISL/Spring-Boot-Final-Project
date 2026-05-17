package kbtu.kz.sensor_service.service;

import kbtu.kz.sensor_service.client.PlantNetworkingClient;
import kbtu.kz.sensor_service.domain.Sensor;
import kbtu.kz.sensor_service.dto.PlantEnvironmentDto;
import kbtu.kz.sensor_service.repository.SensorRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SensorService {
    private final SensorRepository sensorRepository;
    private final PlantNetworkingClient plantNetworkingClient;

    public SensorService(SensorRepository sensorRepository, PlantNetworkingClient plantNetworkingClient) {
        this.sensorRepository = sensorRepository;
        this.plantNetworkingClient = plantNetworkingClient;
    }

    @Scheduled(fixedRate = 60000)
    public void plantsSoilDrying() {
        List<Sensor> allSensors = sensorRepository.findAll();

        for (Sensor sensor : allSensors) {
            try {
                PlantEnvironmentDto plantData = plantNetworkingClient.getPlantEnvironment(sensor.getPlantId());
                double oldMoisture = sensor.getCurrentMoisture();
                double lossValue = calculateLoss(
                        sensor.getPlantId(),
                        plantData.getTemperature(),
                        plantData.getWindSpeed(),
                        plantData.getCloudCover(),
                        plantData.getRainType(),
                        plantData.getSuctionPower()
                );
                double newMoisture = Math.max(0, oldMoisture - lossValue);
                sensor.setCurrentMoisture(newMoisture);
                sensor.setLastUpdate(LocalDateTime.now());
                sensorRepository.save(sensor);

                if (newMoisture < 45.0 && oldMoisture >= 45.0) {
                    plantNetworkingClient.triggerTelegramPost(sensor.getPlantId(), "THIRSTY");
                } else if (newMoisture < 20.0 && oldMoisture >= 20.0) {
                    plantNetworkingClient.triggerTelegramPost(sensor.getPlantId(), "CRITICAL");
                }

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }

    public void drySinglePlant(UUID plantId, double temp, double windSpeed, int clouds, String rainType, double suctionPower) {
        Sensor sensor = getSensorData(plantId);
        double oldMoisture = sensor.getCurrentMoisture();

        double lossValue = calculateLoss(plantId, temp, windSpeed, clouds, rainType, suctionPower);

        double newMoisture = Math.max(0, oldMoisture - lossValue);
        sensor.setCurrentMoisture(newMoisture);
        sensor.setLastUpdate(LocalDateTime.now());

        sensorRepository.save(sensor);
    }

    public double calculateLoss(UUID plantId, double temp, double windSpeed, int clouds, String rainType, double suctionPower) {
        int localTime = LocalDateTime.now().getHour();
        Sensor sensor = getSensorData(plantId);
        double currentMoisture = sensor.getCurrentMoisture();
        double timeModifier = (localTime >= 8 && localTime <= 20) ? 1.5 : 0.3;

        double tempFactor = Math.max(0.1, temp / 20.0);
        double weatherModifier = tempFactor;

        if (!"none".equalsIgnoreCase(rainType)) {
            weatherModifier *= 0.1;
        } else {
            double cloudModifier = 1.0 - (clouds / 100.0) * 0.4;
            double windModifier = 1.0 + (windSpeed * 0.05);
            weatherModifier *= (cloudModifier * windModifier);
        }

        double lossValue = suctionPower * (currentMoisture / 100) * (timeModifier + weatherModifier);

        if (currentMoisture > 0 && lossValue < 0.01) {
            lossValue = 0.01;
        }

        return lossValue;
    }

    public Sensor getSensorData (UUID plantId) {
        return sensorRepository.findById(plantId).orElseGet(() -> {
            Sensor sensor = new Sensor();
            sensor.setPlantId(plantId);
            sensor.setCurrentMoisture(70.0);
            sensor.setLastUpdate(LocalDateTime.now());
            return sensorRepository.save(sensor);
        });
    }

}
