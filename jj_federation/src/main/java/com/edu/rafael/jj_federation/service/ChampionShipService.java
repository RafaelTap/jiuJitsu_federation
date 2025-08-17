package com.edu.rafael.jj_federation.service;

import org.springframework.stereotype.Service;

import com.edu.rafael.jj_federation.dto.championShipDto.ChampionShipCreateDTO;
import com.edu.rafael.jj_federation.model.entities.ChampionShip;
import com.edu.rafael.jj_federation.repository.ChampionShipRepository;

import jakarta.transaction.Transactional;

@Service
public class ChampionShipService {

	private final ChampionShipRepository championShipRepository;

	public ChampionShipService(ChampionShipRepository championShipRepository) {
		this.championShipRepository = championShipRepository;
	}

	// create new championship
	@Transactional
	public ChampionShip newChampionShip(ChampionShipCreateDTO championShipCreateDTO) {
		if (championShipCreateDTO.getCh_name() == null || championShipCreateDTO.getCh_name().isBlank()) {
			throw new IllegalArgumentException("championship can't be null or empty");
		}
		if (championShipCreateDTO.getEvent_date() == null) {
			throw new IllegalArgumentException("event date can't be null");
		}
		ChampionShip championShip = new ChampionShip(championShipCreateDTO.getCh_name(),
				championShipCreateDTO.getEvent_date());
		
		return championShipRepository.save(championShip);

	}

	// read

	// update

	// delete
}
