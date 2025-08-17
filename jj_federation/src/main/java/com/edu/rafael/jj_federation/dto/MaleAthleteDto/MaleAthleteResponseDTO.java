package com.edu.rafael.jj_federation.dto.MaleAthleteDto;

public class MaleAthleteResponseDTO {

	private int m_age;
	private String name;
	private String graduation;
	private String team;

	public MaleAthleteResponseDTO() {

	}

	public MaleAthleteResponseDTO(int m_age, String name, String graduation, String team) {
		this.m_age = m_age;
		this.name = name;
		this.graduation = graduation;
		this.team = team;
	}

	public int getM_age() {
		return m_age;
	}

	public void setM_age(int m_age) {
		this.m_age = m_age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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
