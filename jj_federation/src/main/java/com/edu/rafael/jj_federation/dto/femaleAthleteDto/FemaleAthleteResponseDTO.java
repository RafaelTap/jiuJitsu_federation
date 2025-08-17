package com.edu.rafael.jj_federation.dto.femaleAthleteDto;

public class FemaleAthleteResponseDTO {

	private int f_age;
	private String f_name;
	private String graduation;
	private String team;

	public FemaleAthleteResponseDTO() {

	}

	public FemaleAthleteResponseDTO(Integer f_age, String f_name, String graduation, String team) {
		this.f_age = f_age;
		this.f_name = f_name;
		this.graduation = graduation;
		this.team = team;
	}

	public Integer getF_age() {
		return f_age;
	}

	public void setF_age(Integer f_age) {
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
