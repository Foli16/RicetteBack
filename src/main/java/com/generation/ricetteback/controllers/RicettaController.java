package com.generation.ricetteback.controllers;

import com.generation.ricetteback.model.dtos.RicettaGetDto;
import com.generation.ricetteback.model.dtos.RicettaPostDto;
import com.generation.ricetteback.model.entities.Ricetta;
import com.generation.ricetteback.model.repository.RicettaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/recipes")
public class RicettaController
{
	@Autowired
	RicettaRepository repo;

	@GetMapping
	public List<RicettaGetDto> tiDoTutto()
	{
		return repo.findAllRicettaAsDtos();
//		return repo.findAll().stream().map(r -> new RicettaGetDto(r)).toList();
	}

	@GetMapping("{id}")
	public RicettaGetDto teNeDoUno(@PathVariable long id)
	{
		//return new RicettaGetDto(repo.findById(id).get());
		return repo.findRicettaByIdAsDto(id);
	}

	@PostMapping
	public RicettaGetDto inseriscoRicetta(@RequestBody RicettaPostDto dto)
	{
		Ricetta r = new Ricetta();
		r.setName(dto.getName());
		r.setType(dto.getType());
		r.setIngredients(dto.getIngredients());
		r.setKcal(dto.getKcal());
		r.setPreparationTime(dto.getPreparationTime());

		r = repo.save(r);

		return new RicettaGetDto(r);
	}

	@DeleteMapping("{id}")
	public void okLoDistruggo(@PathVariable long id)
	{
		repo.deleteById(id);
	}

	@PutMapping("{id}")
	public RicettaGetDto chePalleCheSei(@PathVariable long id, @RequestBody RicettaPostDto dto)
	{
		Ricetta r = repo.findById(id).get();
		if(dto.getName() != null)
			r.setName(dto.getName());
		if(dto.getType() != null)
			r.setType(dto.getType());;
		if(dto.getIngredients() != null)
			r.setIngredients(dto.getIngredients());
		if(dto.getKcal() != null)
			r.setKcal(dto.getKcal());
		if(dto.getPreparationTime() != null)
			r.setPreparationTime(dto.getPreparationTime());

		r = repo.save(r);

		return new RicettaGetDto(r);
	}
}
