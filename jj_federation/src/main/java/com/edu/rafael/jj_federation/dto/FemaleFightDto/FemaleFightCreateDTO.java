package com.edu.rafael.jj_federation.dto.FemaleFightDto;

import java.time.LocalDateTime;

import com.edu.rafael.jj_federation.model.entities.FemaleAthlete;

public class FemaleFightCreateDTO {

	private LocalDateTime fight_time;
	private int a_number; // arena number
	private FemaleAthlete femaleAthlete;

	public FemaleFightCreateDTO() {
	}

	public FemaleFightCreateDTO(LocalDateTime fight_time, int a_number, FemaleAthlete femaleAthlete) {
		this.fight_time = fight_time;
		this.a_number = a_number;
		this.femaleAthlete = femaleAthlete;
	}

	public FemaleAthlete getFemaleAthlete() {
		return femaleAthlete;
	}

	public void setFemaleAthlete(FemaleAthlete femaleAthlete) {
		this.femaleAthlete = femaleAthlete;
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

}
