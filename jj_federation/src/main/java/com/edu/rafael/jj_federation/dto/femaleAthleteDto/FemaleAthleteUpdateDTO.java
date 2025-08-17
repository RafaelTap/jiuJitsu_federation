package com.edu.rafael.jj_federation.dto.femaleAthleteDto;

public class FemaleAthleteUpdateDTO {

	private Integer athlete_id;
	private int f_age;
	private String f_name;
	private String graduation;
	private String team;

	public FemaleAthleteUpdateDTO() {

	}

	public FemaleAthleteUpdateDTO(Integer athlete_id, int f_age, String f_name, String graduation, String team) {
		this.athlete_id = athlete_id;
		this.f_age = f_age;
		this.f_name = f_name;
		this.graduation = graduation;
		this.team = team;
	}

	public Integer getAthlete_id() {
		return athlete_id;
	}

	public void setAthlete_id(Integer athlete_id) {
		this.athlete_id = athlete_id;
	}

	public int getF_age() {
		return f_age;
	}

	public void setF_age(int f_age) {
		this.f_age = f_age;
	}

	public String getF_name() {
		return f_name;
	}

	public void setF_name(String f_name) {
		this.f_name = f_name;
	}

	public String getGraduation() {
		return graduation;
	}

	public void setGraduation(String graduation) {
		this.graduation = graduation;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

}
