package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner runner(LibraryRepository repo) {
        return args -> {
            // INSERT
            Library lib = new Library("Spring Boot Book", "JPA Guide", new Date(), "Available");
            repo.save(lib);
            System.out.println("Inserted ID: " + lib.getId());

            // DELETE
            repo.deleteById(lib.getId());
            System.out.println("Deleted ID: " + lib.getId());
        };
    }
}
