package IOT.Aquarium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class AquariumApplication {

	public static void main(String[] args) {
		SpringApplication.run(AquariumApplication.class, args);
	}

}
