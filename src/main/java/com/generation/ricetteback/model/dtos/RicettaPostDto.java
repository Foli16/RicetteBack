package com.generation.ricetteback.model.dtos;

import com.generation.ricetteback.model.enums.DishType;

import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class RicettaPostDto
{
	private String name;
	private DishType type;
	private Set<String> ingredients = new HashSet<>();
	private Integer kcal;
	private Integer preparationTime;
}

