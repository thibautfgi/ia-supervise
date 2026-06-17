package com.timetravel.aimoteur;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entree du moteur backend de TimeTravel Agency.
 * Expose les API REST : chatbot Mistral, recommandation (quiz) et reservation.
 */
@SpringBootApplication
public class AiMoteurApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiMoteurApplication.class, args);
    }
}
