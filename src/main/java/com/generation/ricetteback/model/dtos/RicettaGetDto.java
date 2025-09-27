package com.generation.ricetteback.model.dtos;

import com.generation.ricetteback.model.entities.Ricetta;
import com.generation.ricetteback.model.enums.DishType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RicettaGetDto
{
	private Long id;
	private String name;
	private DishType type;
	private Set<String> ingredients = new HashSet<>();
	private Integer kcal;
	private Integer preparationTime;

	public RicettaGetDto(Ricetta r)
	{
		id = r.getId();
		name = r.getName();
		type = r.getType();
		ingredients = r.getIngredients();
		kcal = r.getKcal();
		preparationTime = r.getPreparationTime();
	}
}
