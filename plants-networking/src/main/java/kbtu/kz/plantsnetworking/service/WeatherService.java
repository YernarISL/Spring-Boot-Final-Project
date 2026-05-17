package kbtu.kz.plantsnetworking.service;

import kbtu.kz.plantsnetworking.client.WeatherClient;
import kbtu.kz.plantsnetworking.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    @Autowired
    WeatherClient weatherClient;

    @Value("${app.security.api-key}")
    private String apiKey;

    public WeatherResponse getWeather() {
        return weatherClient.getWeatherData(
                "almaty",
                "current",
                "en",
                "metric",
                apiKey
        );
    }

//    // mock weather api
//    public WeatherResponse getWeather() {
//        WeatherResponse mock = new WeatherResponse();
//        WeatherResponse.Current current = new WeatherResponse.Current();
//        current.setTemperature(28.5);
//        current.setCloudCover(10);
//
//        WeatherResponse.Wind wind = new WeatherResponse.Wind();
//        wind.setSpeed(4.2);
//        current.setWind(wind);
//
//        WeatherResponse.Precipitation prep = new WeatherResponse.Precipitation();
//        prep.setType("none");
//        current.setPrecipitation(prep);
//
//        mock.setCurrent(current);
//        return mock;
//    }
}
