package fan.company.springadvancedeop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SpringAdvancedEopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAdvancedEopApplication.class, args);
    }

}
