package com.edu.rafael.jj_federation.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edu.rafael.jj_federation.model.entities.Arena;
import com.edu.rafael.jj_federation.model.entities.ChampionShip;
import com.edu.rafael.jj_federation.repository.ArenaRepository;

@RestController
@RequestMapping("/api/arenas")
public class ArenaController {
	
	@Autowired // create automatically an object into repository. (dependence injection, inversion control)
	ArenaRepository arenaRepository;

	@PostMapping("/new-arena")
	public Arena newArena(@RequestParam int number, ChampionShip championShip_id) {
		Arena arena = new Arena(number, championShip_id);
		arenaRepository.save(arena);
		return arena;
	}

}
