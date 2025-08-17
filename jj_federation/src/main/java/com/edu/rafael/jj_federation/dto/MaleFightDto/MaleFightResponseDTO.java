package com.edu.rafael.jj_federation.dto.MaleFightDto;

import java.time.LocalDateTime;
import java.util.List;

import com.edu.rafael.jj_federation.model.entities.MaleAthlete;

public class MaleFightResponseDTO {

	private LocalDateTime fight_time;
	private int Arena;
	private List<MaleAthlete> maleAthletes;

	public MaleFightResponseDTO() {

	}

	public MaleFightResponseDTO(LocalDateTime fight_time, int arena, List<MaleAthlete> maleAthletes) {
		this.fight_time = fight_time;
		Arena = arena;
		this.maleAthletes = maleAthletes;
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

	public List<MaleAthlete> getMaleAthletes() {
		return maleAthletes;
	}

	public void setMaleAthlete(List<MaleAthlete> maleAthlete) {
		this.maleAthletes = maleAthlete;
	}

}
