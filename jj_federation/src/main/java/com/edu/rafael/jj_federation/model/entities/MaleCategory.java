package com.edu.rafael.jj_federation.model.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "male_category")
public class MaleCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int category_id;

	private String c_name;

	private String weight;

	private int c_age;

	// relationship: many to many
	@ManyToMany
	@JoinTable(name = "maleathlete_malecategory", joinColumns = @JoinColumn(referencedColumnName = "category_id"), inverseJoinColumns = @JoinColumn(referencedColumnName = "athlete_id"))
	private List<MaleAthlete> maleAthleteList;

	public MaleCategory() {

	}

	public int getId() {
		return category_id;
	}

	public void setId(int id) {
		this.category_id = id;
	}

	public String getName() {
		return c_name;
	}

	public void setName(String name) {
		this.c_name = name;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public int getAge() {
		return c_age;
	}

	public void setAge(int age) {
		this.c_age = age;
	}

	public List<MaleAthlete> getMaleAthlete() {
		return maleAthleteList;
	}

	public void setMaleAthlete(List<MaleAthlete> maleAthlete) {
		maleAthleteList = maleAthlete;
	}

}
