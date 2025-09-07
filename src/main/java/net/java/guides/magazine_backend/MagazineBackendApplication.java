package net.java.guides.magazine_backend;

import net.java.guides.magazine_backend.entity.*;
import net.java.guides.magazine_backend.repository.CategoryRepository;
import net.java.guides.magazine_backend.repository.NewsRepository;
import net.java.guides.magazine_backend.repository.OpportunitiesRepository;
import net.java.guides.magazine_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Calendar;
import java.time.LocalDateTime;

import java.util.stream.Stream;

@SpringBootApplication
public class MagazineBackendApplication  {

	public static void main(String[] args) {
		SpringApplication.run(MagazineBackendApplication.class, args);
	}
//cette methode c est la 1 ere a executer par spring
	//elle est sous forme d un bbean qui est un composant
@Bean
CommandLineRunner start(UserRepository userRepository, NewsRepository newsRepository,

						CategoryRepository categoryRepository, OpportunitiesRepository opportunitiesRepository) {

		return args -> {
			System.out.println("Démarrage de l'initialisation...");

			// Création des catégories
		categorieNews tech = new categorieNews(); tech.setName("Tech");
		categorieNews ai = new categorieNews(); ai.setName("Intelligence Artificielle");
		categorieNews iot = new categorieNews(); iot.setName("IoT");
		categorieNews dev = new categorieNews(); dev.setName("Développement");
		categorieNews design = new categorieNews(); design.setName("Design");

		tech = categoryRepository.save(tech);
		ai = categoryRepository.save(ai);
		iot = categoryRepository.save(iot);
		dev = categoryRepository.save(dev);
		design = categoryRepository.save(design);






		// Création des articles = news
		String[] titres = {"Les bases du Java", "Introduction à l'IA", "IoT dans l'agriculture",
				"Design UI/UX moderne", "Spring Boot avancé", "React pour débutants"};
		categorieNews[] categories = {dev, ai, iot, design, dev, dev};

		for (int i = 0; i < titres.length; i++) {
			news article = new news();
			article.setTitre(titres[i]);
			article.setAuteur("Auteur " + (i + 1));
			article.setContent("Contenu détaillé de l'article : " + titres[i]);
			article.setStatus(i % 2 == 0 ? "published" : "draft");
			article.setCategory(categories[i]);

			// Ajout de la date avec décalage
			article.setDatePub(LocalDateTime.now().minusDays(i * 2));


			newsRepository.save(article);
		}

		// Création des opportunités professionnelles
		//opportunitees = job
			String[] types = {"CDI", "CDD", "Stage", "Freelance"};
			String[] companies = {"OCP", "CGI", "IBM", "Microsoft"};
			String[] locations = {"Casablanca", "Rabat", "Safi", "Tanger"};

			for (int i = 0; i < 8; i++) {
				opportunitees opp = new opportunitees();
				opp.setTitle("Offre " + (i + 1) + " pour développeurs");
				opp.setCompany(companies[i % companies.length]);
				opp.setSalary(8000 + i * 1000);
				opp.setType(types[i % types.length]);
				opp.setLocation(locations[i % locations.length]);
				opp.setDeadline(LocalDateTime.now());

				opportunitiesRepository.save(opp);
			}

	};
}

}
