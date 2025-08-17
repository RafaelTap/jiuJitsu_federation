package com.edu.rafael.jj_federation.model.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "arena")
public class Arena {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int arena_id;

	private int a_number;

	// relationship: many to one
	@ManyToOne
	@JoinColumn(name = "championship_id")
	private ChampionShip championShip;

	// relationship: one to many
	@OneToMany(mappedBy = "arena")
	private List<FemaleFight> femaleFightList;

	// relationship: one to many
	@OneToMany(mappedBy = "arena")
	private List<MaleFight> maleFightList;


	public Arena(int a_number, ChampionShip championShip) {
		this.a_number = a_number;
		this.championShip = championShip;
		
	}

	public int getArena_id() {
		return arena_id;
	}

	public void setArena_id(int arena_id) {
		this.arena_id = arena_id;
	}

	public int getA_number() {
		return a_number;
	}

	public void setA_number(int a_number) {
		this.a_number = a_number;
	}

	public ChampionShip getChampionShip_id() {
		return championShip;
	}

	public void setChampionShip_id(ChampionShip championShip_id) {
		this.championShip = championShip_id;
	}

	public List<FemaleFight> getFemaleFigtList() {
		return femaleFightList;
	}

	public void setFemaleFigtList(List<FemaleFight> femaleFigtList) {
		this.femaleFightList = femaleFigtList;
	}

	public List<MaleFight> getMaleFigthList() {
		return maleFightList;
	}

	public void setMaleFigthList(List<MaleFight> maleFigthList) {
		this.maleFightList = maleFigthList;
	}

}