package com.edu.rafael.jj_federation.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.edu.rafael.jj_federation.dto.arenaDto.ArenaCreateDTO;
import com.edu.rafael.jj_federation.model.entities.Arena;
import com.edu.rafael.jj_federation.model.entities.ChampionShip;
import com.edu.rafael.jj_federation.repository.ArenaRepository;
import com.edu.rafael.jj_federation.repository.ChampionShipRepository;

import jakarta.transaction.Transactional;

@Service
public class ArenaService {

	private final ArenaRepository arenaRepository;
	private final ChampionShipRepository championShipRepository;

	public ArenaService(ArenaRepository arenaRepository, ChampionShipRepository championShipRepository) {
		this.arenaRepository = arenaRepository;
		this.championShipRepository = championShipRepository;
	}

	// create arena
	@Transactional
	public Arena newArena(ArenaCreateDTO arenaCreateDTO) {
		ChampionShip championShip = championShipRepository.findById(arenaCreateDTO.getChampionShip_id())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"ChampionShip not found with id: " + arenaCreateDTO.getChampionShip_id()));
		Arena arena = new Arena(arenaCreateDTO.getA_number(), championShip);
		return arenaRepository.save(arena);
	}
}
