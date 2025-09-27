package com.generation.ricetteback;

import com.generation.ricetteback.model.entities.Ricetta;
import com.generation.ricetteback.model.enums.DishType;
import com.generation.ricetteback.model.repository.RicettaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
class RicetteBackApplicationTests
{
	@Autowired
	RicettaRepository repo;

	@Test
	void contextLoads()
	{
		Ricetta pastaCarbonara = new Ricetta();
		pastaCarbonara.setName("Pasta alla Carbonara");
		pastaCarbonara.setType(DishType.Primo);
		pastaCarbonara.setIngredients(Set.of("Pasta", "Uova", "Guanciale", "Pecorino Romano", "Pepe"));
		pastaCarbonara.setKcal(650);
		pastaCarbonara.setPreparationTime(25);
		repo.save(pastaCarbonara);

		Ricetta polloArrosto = new Ricetta();
		polloArrosto.setName("Pollo Arrosto");
		polloArrosto.setType(DishType.Secondo);
		polloArrosto.setIngredients(Set.of("Pollo", "Rosmarino", "Aglio", "Olio d'oliva", "Sale", "Pepe"));
		polloArrosto.setKcal(400);
		polloArrosto.setPreparationTime(90);
		repo.save(polloArrosto);

		Ricetta tiramisu = new Ricetta();
		tiramisu.setName("Tiramisù");
		tiramisu.setType(DishType.Dolce);
		tiramisu.setIngredients(Set.of("Mascarpone", "Uova", "Zucchero", "Savoiardi", "Caffè", "Cacao amaro"));
		tiramisu.setKcal(500);
		tiramisu.setPreparationTime(40);
		repo.save(tiramisu);

		Ricetta insalataMista = new Ricetta();
		insalataMista.setName("Insalata Mista");
		insalataMista.setType(DishType.Contorno);
		insalataMista.setIngredients(Set.of("Lattuga", "Pomodori", "Carote", "Cipolla", "Olio d'oliva", "Aceto", "Sale"));
		insalataMista.setKcal(120);
		insalataMista.setPreparationTime(10);
		repo.save(insalataMista);

		Ricetta lasagna = new Ricetta();
		lasagna.setName("Lasagna alla Bolognese");
		lasagna.setType(DishType.Primo);
		lasagna.setIngredients(Set.of("Pasta all'uovo", "Ragù", "Besciamella", "Parmigiano"));
		lasagna.setKcal(800);
		lasagna.setPreparationTime(120);
		repo.save(lasagna);

	}

}
