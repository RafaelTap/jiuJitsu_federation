package com.edu.rafael.jj_federation.model.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "team")
public class Team {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int team_id;

	private String t_name;
	
	@OneToOne
	private TeamLeader teamLeader;

	// relationship: one to many | done
	@OneToMany(mappedBy = "team")
	private List<MaleAthlete> maleAthleteList;

	// relationship: one to many | done
	@OneToMany(mappedBy = "team")
	private List<FemaleAthlete> femaleAthleteList;

	public Team() {
		
	}

	public int getId() {
		return team_id;
	}

	public void setId(int id) {
		this.team_id = id;
	}

	public String getName() {
		return t_name;
	}

	public void setName(String name) {
		this.t_name = name;
	}

	public List<MaleAthlete> getMaleAthleteList() {
		return maleAthleteList;
	}

	public void setMaleAthleteList(List<MaleAthlete> maleAthleteList) {
		this.maleAthleteList = maleAthleteList;
	}

	public List<FemaleAthlete> getFemaleAthleteList() {
		return femaleAthleteList;
	}

	public void setFemaleAthleteList(List<FemaleAthlete> femaleAthleteList) {
		this.femaleAthleteList = femaleAthleteList;
	}

}