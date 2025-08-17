package com.edu.rafael.jj_federation.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edu.rafael.jj_federation.model.entities.FemaleAthlete;
import com.edu.rafael.jj_federation.model.entities.Team;
import com.edu.rafael.jj_federation.repository.FemaleAthleteRepository;

@RestController
@RequestMapping("/api/female-athletes")
public class FemaleAthleteController {
	
	@Autowired
	FemaleAthleteRepository femaleAthleteRepository;
	
	@PostMapping
	public FemaleAthlete newFemaleAthlete(@RequestParam int f_age, String name, String graduation, Team team_id) {
		
		FemaleAthlete femaleAthlete = new FemaleAthlete(f_age, name, graduation, team_id);
		femaleAthleteRepository.save(femaleAthlete);
		return femaleAthlete;
	}
	
	

}
