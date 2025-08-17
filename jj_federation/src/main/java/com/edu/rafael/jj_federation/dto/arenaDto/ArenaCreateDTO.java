package com.edu.rafael.jj_federation.dto.arenaDto;

public class ArenaCreateDTO {

	private int a_number;
	private int championShip_id;

	public ArenaCreateDTO() {

	}

	public ArenaCreateDTO(int a_number, int championShip_id) {
		this.a_number = a_number;
		this.championShip_id = championShip_id;
	}

	public int getA_number() {
		return a_number;
	}

	public void setA_number(int a_number) {
		this.a_number = a_number;
	}

	public int getChampionShip_id() {
		return championShip_id;
	}

	public void setChampionShip_id(int championShip_id) {
		this.championShip_id = championShip_id;
	}

}
