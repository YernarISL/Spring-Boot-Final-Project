package kbtu.kz.plantsnetworking.client;

import kbtu.kz.plantsnetworking.client.interceptor.FeignWeatherInterceptor;
import kbtu.kz.plantsnetworking.dto.WeatherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "weather-client", url = "${app.security.base-url}")
public interface WeatherClient {
    @GetMapping("/point")
    WeatherResponse getWeatherData(@RequestParam("place_id") String placeId,
                                   @RequestParam("sections") String sections,
                                   @RequestParam("language") String language,
                                   @RequestParam("units") String units,
                                   @RequestParam("key") String apiKey);
}
