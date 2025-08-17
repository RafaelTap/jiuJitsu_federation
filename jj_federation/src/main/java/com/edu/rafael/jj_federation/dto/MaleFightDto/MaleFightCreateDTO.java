package com.edu.rafael.jj_federation.dto.MaleFightDto;

import java.time.LocalDateTime;

import com.edu.rafael.jj_federation.model.entities.MaleAthlete;

public class MaleFightCreateDTO {

	private LocalDateTime fight_time;
	private int Arena;
	private MaleAthlete maleAthlete;

	public MaleFightCreateDTO() {

	}

	public MaleFightCreateDTO(LocalDateTime fight_time, int arena, MaleAthlete maleAthlete) {
		this.fight_time = fight_time;
		Arena = arena;
		this.maleAthlete = maleAthlete;
	}

	public LocalDateTime getFight_time() {
		return fight_time;
	}

	public void setFight_time(LocalDateTime fight_time) {
		this.fight_time = fight_time;
	}

	public int getArena() {
		return Arena;
	}

	public void setArena(int arena) {
		Arena = arena;
	}

	public MaleAthlete getMaleAthlete() {
		return maleAthlete;
	}

	public void setMaleAthlete(MaleAthlete maleAthlete) {
		this.maleAthlete = maleAthlete;
	}

}
