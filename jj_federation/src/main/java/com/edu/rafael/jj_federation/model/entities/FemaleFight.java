package com.edu.rafael.jj_federation.model.entities;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "female_fight")
public class FemaleFight {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int fight_id;

	private LocalDateTime fight_time;

	// relationship: many to one
	@ManyToOne
	@JoinColumn(name = "arena_id")
	private Arena arena;

	// relationship: many to many (two people)
	@ManyToMany
	@JoinTable(name = "femalefight_femaleathlete", joinColumns = @JoinColumn(referencedColumnName = "fight_id"), inverseJoinColumns = @JoinColumn(referencedColumnName = "athlete_id"))
	private List<FemaleAthlete> femaleAthleteList;

	public FemaleFight() {

	}

	public int getId() {
		return fight_id;
	}

	public void setId(int id) {
		this.fight_id = id;
	}

	public LocalDateTime getTime() {
		return fight_time;
	}

	public void setTime(LocalDateTime time) {
		this.fight_time = time;
	}

	public Arena getArena() {
		return arena;
	}

	public void setArena(Arena arena) {
		this.arena = arena;
	}

	public List<FemaleAthlete> getFemaleAthlete() {
		return femaleAthleteList;
	}

	public void setFemaleAthlete(List<FemaleAthlete> femaleAthlete) {
		femaleAthleteList = femaleAthlete;
	}

}
