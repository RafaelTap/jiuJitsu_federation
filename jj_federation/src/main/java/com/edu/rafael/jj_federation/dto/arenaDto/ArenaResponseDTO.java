package com.edu.rafael.jj_federation.dto.arenaDto;

public class ArenaResponseDTO {

	private int arena_id;
	private int a_number;
	private String championShipName;

	public ArenaResponseDTO() {

	}

	public ArenaResponseDTO(Integer arena_id, int a_number, String championShipName) {
		this.a_number = a_number;
		this.championShipName = championShipName;
	}

	public Integer getArena_id() {
		return arena_id;
	}

	public void setArena_id(Integer arena_id) {
		this.arena_id = arena_id;
	}

	public int getA_number() {
		return a_number;
	}

	public void setA_number(int a_number) {
		this.a_number = a_number;
	}

	public String getChampionShipName() {
		return championShipName;
	}

	public void setChampionShipName(String championShipName) {
		this.championShipName = championShipName;
	}

}
