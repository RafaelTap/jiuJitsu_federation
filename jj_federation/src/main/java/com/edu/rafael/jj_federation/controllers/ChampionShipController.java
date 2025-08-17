package com.edu.rafael.jj_federation.controllers;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edu.rafael.jj_federation.model.entities.ChampionShip;
import com.edu.rafael.jj_federation.repository.ChampionShipRepository;

@RestController
@RequestMapping("/api/championships")
public class ChampionShipController {

	@Autowired
	ChampionShipRepository championShipRepository;

	@PostMapping("/new-championship")
	public ChampionShip newChampionShip(@RequestParam String name, LocalDate event_date) {
		ChampionShip championShip = new ChampionShip(name, event_date);
		championShipRepository.save(championShip);
		return championShip;
	}

}
