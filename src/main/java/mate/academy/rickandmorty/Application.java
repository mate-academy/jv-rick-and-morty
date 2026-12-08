package mate.academy.rickandmorty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    private static final String URL = "https://rickandmortyapi.com/api/character";

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
