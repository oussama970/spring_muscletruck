package com.muscletrack.config;

import com.muscletrack.model.Exercise;
import com.muscletrack.model.User;
import com.muscletrack.repository.ExerciseRepository;
import com.muscletrack.repository.UserRepository;
import com.muscletrack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // Créer un utilisateur par défaut si nécessaire
        if (userRepository.count() == 0) {
            User user = new User();
            user.setUsername("athlete");
            user.setEmail("athlete@example.com");
            user.setPassword("password123");
            userService.createUser(user);
        }

        // Créer des exercices par défaut
        if (exerciseRepository.count() == 0) {
            List<Exercise> exercises = List.of(
                    new Exercise("Développé Couché", "Pectoraux", "Exercice de base pour développer les pectoraux avec une barre"),
                    new Exercise("Développé Incliné", "Pectoraux", "Exercice pour la partie supérieure des pectoraux"),
                    new Exercise("Écarté Couché", "Pectoraux", "Isolation des pectoraux avec haltères"),
                    new Exercise("Squat", "Jambes", "Exercice complet pour les jambes et les fessiers"),
                    new Exercise("Squat Avant", "Jambes", "Variante du squat sollicitant davantage les quadriceps"),
                    new Exercise("Presse à Cuisses", "Jambes", "Exercice guidé pour les jambes"),
                    new Exercise("Fentes", "Jambes", "Exercice unilatéral pour les jambes"),
                    new Exercise("Soulevé de Terre", "Dos", "Exercice pour le dos, les jambes et la chaîne postérieure"),
                    new Exercise("Tirage Vertical", "Dos", "Développement du dos en largeur"),
                    new Exercise("Rowing Barre", "Dos", "Exercice pour l'épaisseur du dos"),
                    new Exercise("Curl Biceps", "Biceps", "Isolation des biceps avec haltères ou barre"),
                    new Exercise("Curl Marteau", "Biceps", "Sollicitation des brachiaux et biceps"),
                    new Exercise("Extensions Triceps", "Triceps", "Isolation des triceps à la poulie"),
                    new Exercise("Barre au Front", "Triceps", "Extension des triceps avec barre"),
                    new Exercise("Développé Épaules", "Épaules", "Développement des épaules avec haltères"),
                    new Exercise("Élévations Latérales", "Épaules", "Développement de la largeur des épaules"),
                    new Exercise("Crunch", "Abdominaux", "Renforcement des abdominaux supérieurs"),
                    new Exercise("Relevé de Jambes", "Abdominaux", "Travail des abdominaux inférieurs"),
                    new Exercise("Planche", "Abdominaux", "Gainage abdominal statique"),
                    new Exercise("Mollets Debout", "Mollets", "Développement des mollets")
            );

            exerciseRepository.saveAll(exercises);
        }
    }
}