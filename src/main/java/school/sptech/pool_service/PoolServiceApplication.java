package school.sptech.pool_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PoolServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PoolServiceApplication.class, args);
	}

}
