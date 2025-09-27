package com.generation.ricetteback.model.repository;

import com.generation.ricetteback.model.dtos.RicettaGetDto;
import com.generation.ricetteback.model.entities.Ricetta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RicettaRepository extends JpaRepository<Ricetta,Long>
{
	@Query("select new com.generation.ricetteback.model.dtos.RicettaGetDto(r) from Ricetta r")
	List<RicettaGetDto> findAllRicettaAsDtos();

	@Query("select new com.generation.ricetteback.model.dtos.RicettaGetDto(r) from Ricetta r where r.id = :id")
	RicettaGetDto findRicettaByIdAsDto(Long id);
}
