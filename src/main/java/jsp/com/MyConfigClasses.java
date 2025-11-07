package jsp.com;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfigClasses {

    @Bean
    Random random() {
        return new Random();
    }
}
