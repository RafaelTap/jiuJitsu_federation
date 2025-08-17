package com.edu.rafael.jj_federation.model.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "male_athlete")
public class MaleAthlete {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "athlete_id")
	private int athlete_id;

	private int m_age;

	private String m_name;

	private String graduation;

	// relationship: many to one | done
	@ManyToOne
	@JoinColumn(name = "team_id")
	private Team team;

	// relationship: many to many | done
	@ManyToMany(mappedBy = "maleAthleteList")
	private List<MaleFight> maleFigtList;

	// relationship: many to many federation
	@ManyToMany(mappedBy = "maleAthleteList")
	private List<MaleCategory> maleCategoryList;

	public MaleAthlete() {

	}

	public int getId() {
		return athlete_id;
	}

	public void setId(int id) {
		this.athlete_id = id;
	}

	public int getAge() {
		return m_age;
	}

	public void setAge(int age) {
		this.m_age = age;
	}

	public String getName() {
		return m_name;
	}

	public void setName(String name) {
		this.m_name = name;
	}

	public String getGraduation() {
		return graduation;
	}

	public void setGraduation(String graduation) {
		this.graduation = graduation;
	}

	public Team getTeam() {
		return team;
	}
}