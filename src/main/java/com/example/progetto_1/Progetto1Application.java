package com.example.progetto_1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Progetto1Application { // Il nome della tua classe principale

    public static void main(String[] args) {
        SpringApplication.run(Progetto1Application.class, args);
    }

    // Questo metodo esegue il codice una volta che Spring Boot è partito
    @Bean
    public CommandLineRunner demo(BookRepository repository) {
        return (args) -> {
            // Salva alcuni libri all'avvio nel database H2
            repository.save(new Book(null, "Il Nome della Rosa", "Umberto Eco", 1980));
            repository.save(new Book(null, "1984", "George Orwell", 1949));
            System.out.println(">>> Dati iniziali dei libri salvati.");
        };
    }
}