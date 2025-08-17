package com.edu.rafael.jj_federation.model.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "female_athlete")
public class FemaleAthlete {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int athlete_id;

	private int f_age;

	private String f_name;

	private String graduation;

	@ManyToOne
	@JoinColumn(name = "team_id")
	private Team team;

	// relationship: many to many | done
	@ManyToMany(mappedBy = "femaleAthleteList")
	private List<FemaleFight> femaleFigthList;

	// relationship:many to many --> the athlete can be in two category in the same
	// championship (weight and absolute) | done
	@ManyToMany(mappedBy = "femaleAthleteList")
	private List<FemaleCategory> femaleCategoryList;

	public FemaleAthlete(int f_age, String name, String graduation, Team team_id) {
		this.f_age = f_age;
		this.f_name = name;
		this.graduation = graduation;
		this.team = team_id;

	}

	public int getId() {
		return athlete_id;
	}

	public void setId(int id) {
		this.athlete_id = id;
	}

	public int getAge() {
		return f_age;
	}

	public void setAge(int age) {
		this.f_age = age;
	}

	public String getName() {
		return f_name;
	}

	public void setName(String name) {
		this.f_name = name;
	}

	public String getGraduation() {
		return graduation;
	}

	public void setGraduation(String graduation) {
		this.graduation = graduation;
	}

	public List<FemaleFight> getFemaleFigthList() {
		return femaleFigthList;
	}

	public void setFemaleFigthList(List<FemaleFight> femaleFigthList) {
		this.femaleFigthList = femaleFigthList;
	}

	public List<FemaleCategory> getFemaleCategory() {
		return femaleCategoryList;
	}

	public void setFemaleCategory(List<FemaleCategory> femaleCategory) {
		this.femaleCategoryList = femaleCategory;
	}

}