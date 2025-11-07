package jsp.com.vidyapeeta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"jsp.com.vidyapeeta", "jsp.com.helper"})
@SpringBootApplication
public class VidyapeetaApplication {

	public static void main(String[] args) {
		SpringApplication.run(VidyapeetaApplication.class, args);
	}

}
