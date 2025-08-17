package com.edu.rafael.jj_federation.dto.FemaleFightDto;

import java.time.LocalDateTime;
import java.util.List;

import com.edu.rafael.jj_federation.model.entities.FemaleAthlete;

public class FemaleFigthResponseDTO {
	private LocalDateTime fight_time;
	private int a_number; // arena number
	private List<FemaleAthlete> femaleAthletes;

	public FemaleFigthResponseDTO() {

	}

	public FemaleFigthResponseDTO(LocalDateTime fight_time, int a_number, List<FemaleAthlete> femaleAthletes) {
		this.fight_time = fight_time;
		this.a_number = a_number;
		this.femaleAthletes = femaleAthletes;
	}

	public LocalDateTime getFight_time() {
		return fight_time;
	}

	public void setFight_time(LocalDateTime fight_time) {
		this.fight_time = fight_time;
	}

	public int getA_number() {
		return a_number;
	}

	public void setA_number(int a_number) {
		this.a_number = a_number;
	}

	public List<FemaleAthlete> getFemaleAthletes() {
		return femaleAthletes;
	}

	public void setFemaleAthletes(List<FemaleAthlete> femaleAthletes) {
		this.femaleAthletes = femaleAthletes;
	}

}
