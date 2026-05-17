package kbtu.kz.plantsnetworking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableFeignClients("kbtu.kz.plantsnetworking.client")
public class PlantsNetworkingApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlantsNetworkingApplication.class, args);
	}

}
