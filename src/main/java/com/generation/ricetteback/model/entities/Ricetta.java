package com.generation.ricetteback.model.entities;

import com.generation.ricetteback.model.enums.DishType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Ricetta
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@NotNull @NotBlank
	private String name;
	@Enumerated(EnumType.STRING)
	private DishType type;
	@ElementCollection(fetch = FetchType.EAGER)
	private Set<String> ingredients = new HashSet<>();
	private int kcal;
	private int preparationTime;
}
