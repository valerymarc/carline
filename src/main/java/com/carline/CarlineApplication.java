package com.carline;


import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.util.StreamUtils;

import com.carline.entity.User;
import com.carline.entity.Voiture;
import com.carline.enums.UserRole;
import com.carline.repository.UserRepository;
import com.carline.repository.VoitureRepository;
import com.github.javafaker.Faker;

@SpringBootApplication
public class CarlineApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarlineApplication.class, args);
		System.out.println("BONJOUR VALERY MARC");
		System.out.println(UserRole.CLIENT.name());
	}
	
	
	// Génère une date aléatoire (jour, mois, année) entre 2000 et 2025
    public java.util.Date generateRandomDate() {
        int year = ThreadLocalRandom.current().nextInt(2000, 2026);
        int month = ThreadLocalRandom.current().nextInt(0, 12);  // Janvier = 0 en Calendar
        int day = ThreadLocalRandom.current().nextInt(1, 29);    // Jusqu'à 28 pour éviter invalidité date

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }
	
     
  // Méthode utilitaire pour lire une image depuis resources en byte[]
     public byte[] loadImageAsBytes(String imagePath) throws IOException {
         try (InputStream is = getClass().getResourceAsStream(imagePath)) {
             if (is == null) {
                 throw new IOException("Image not found: " + imagePath);
             }
             return StreamUtils.copyToByteArray(is);
         }
     }

	@Bean
	CommandLineRunner loadFakeData(VoitureRepository voitureRepo, UserRepository userRepo) {
	    return args -> {
	        Faker faker = new Faker();	
	        
	        List<String> images = List.of(
	                "/images/mercedes.jfif",
	                "/images/nissan.jfif",
	                "/images/tesla.jfif",
	                "/images/toyota.jfif",
	                "/images/volkswagen.jfif"
	            );
	        
	        Random random = new Random();
	        
	        
	        for(int i=0; i<6; i++) {
	        	Voiture voiture = new Voiture();
	        	voiture.setNom("Model " + faker.bothify("???###"));
	            //voiture.setMarque(faker.company().name());
	        	voiture.setMarque(faker.options().option("BMW", "AUDI", "FERRARI", "TESLA", "VOLVO", "TOYOTA", "HONDA", "FORD", "NISSAN", "HYUNDAI", "LEXUS", "KIA", "HAVAL"));
	            //voiture.setType(faker.options().option("Citadine", "SUV", "Berline", "Coupé", "Break"));
	        	voiture.setType(faker.options().option("Petrole", "Hybride", "Diesel", "Electrique", "CNG"));
	            voiture.setTransmission(faker.options().option("Manuelle", "Automatique"));
	            //voiture.setCouleur(faker.color().name());
	            voiture.setCouleur(faker.options().option("Rouge", "Blanc", "Bleue", "Noir", "Orange", "Vert", "Gris", "Argentée"));
	            voiture.setEstVendu(faker.bool().bool());
	            voiture.setDescription(faker.lorem().sentence(10));
	            voiture.setPrix(faker.number().randomDouble(2, 5000, 50000));
	            voiture.setAnnee(this.generateRandomDate());
	            //voiture.setImg(this.generateFakeImageBytes());
	            String randomImagePath = images.get(random.nextInt(images.size()));
	            voiture.setImg(loadImageAsBytes(randomImagePath));
	            User client = userRepo.findFirstByEmail("jean@hotmail.com").orElseThrow(() -> new RuntimeException("Client non trouvé"));
	            voiture.setUser(client);
	            voitureRepo.save(voiture);
	        }
	        
	        
	        for(int j=0; j<6; j++) {
	        	Voiture voiture = new Voiture();
	        	voiture.setNom("Model " + faker.bothify("???###"));
	            voiture.setMarque(faker.company().name());
	            voiture.setType(faker.options().option("Citadine", "SUV", "Berline", "Coupé", "Break"));
	            voiture.setTransmission(faker.options().option("Manuelle", "Automatique"));
	            voiture.setCouleur(faker.color().name());
	            voiture.setEstVendu(faker.bool().bool());
	            voiture.setDescription(faker.lorem().sentence(10));
	            voiture.setPrix(faker.number().randomDouble(2, 5000, 50000));
	            voiture.setAnnee(this.generateRandomDate());
	            //voiture.setImg(this.generateFakeImageBytes());
	            String randomImagePath = images.get(random.nextInt(images.size()));
	            voiture.setImg(loadImageAsBytes(randomImagePath));
	            User client = userRepo.findFirstByEmail("marc@hotmail.com").orElseThrow(() -> new RuntimeException("Client non trouvé"));
	            voiture.setUser(client);
	            voitureRepo.save(voiture);
	        }
	    };
	}

}
