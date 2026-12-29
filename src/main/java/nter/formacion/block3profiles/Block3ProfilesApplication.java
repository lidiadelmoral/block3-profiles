package nter.formacion.block3profiles;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Block3ProfilesApplication {
    @Value("${bd.url}")
    private String url;
    public static void main(String[] args) {
        SpringApplication.run(Block3ProfilesApplication.class, args);
    }
    @Bean
    CommandLineRunner testBd() {
        return args -> {
            System.out.println("BD URL: " + url);
        };
        }
}
