package kbtu.kz.plantsnetworking.client.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;

public class FeignWeatherInterceptor implements RequestInterceptor {
    @Value("${app.security.api-key}")
    private String apiKey;

    @Override
    public void apply(RequestTemplate requestTemplate) {
        System.out.println("=== FEIGN INTERCEPTOR KEY: " + apiKey + " ===");

        if (apiKey != null && !apiKey.isBlank()) {
            requestTemplate.query("key", apiKey);
        }
    }
}
