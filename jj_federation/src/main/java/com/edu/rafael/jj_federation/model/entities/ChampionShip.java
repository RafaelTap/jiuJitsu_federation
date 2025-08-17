package com.edu.rafael.jj_federation.model.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "championship")
public class ChampionShip {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int championShip_id;

	@Column(name = "ch_name")
	private String ch_name;

	private LocalDate event_date;

	// relationship: one to many
	@OneToMany(mappedBy = "championShip")
	private List<Arena> arena;

	public ChampionShip() {

	}

	public ChampionShip(String name, LocalDate event_date) {
		this.ch_name = name;
		this.event_date = event_date;
	}

	public int getId() {
		return championShip_id;
	}

	public void setId(int id) {
		this.championShip_id = id;
	}

	public String getName() {
		return ch_name;
	}

	public void setName(String name) {
		this.ch_name = name;
	}

	public LocalDate getDate() {
		return event_date;
	}

	public void setDate(LocalDate date) {
		this.event_date = date;
	}

	public List<Arena> getArena() {
		return arena;
	}

	public void setArena(List<Arena> arena) {
		this.arena = arena;
	}

}
