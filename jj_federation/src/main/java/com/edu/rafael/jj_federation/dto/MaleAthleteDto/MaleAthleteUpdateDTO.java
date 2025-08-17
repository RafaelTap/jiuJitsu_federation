package com.edu.rafael.jj_federation.dto.MaleAthleteDto;

public class MaleAthleteUpdateDTO {

	private Integer athlete_id;
	private int m_age;
	private String m_name;
	private String graduation;
	private String team;

	public MaleAthleteUpdateDTO() {

	}

	public MaleAthleteUpdateDTO(Integer athlete_id, int m_age, String m_name, String graduation, String team) {
		this.athlete_id = athlete_id;
		this.m_age = m_age;
		this.m_name = m_name;
		this.graduation = graduation;
		this.team = team;
	}

	public Integer getAthlete_id() {
		return athlete_id;
	}

	public void setAthlete_id(Integer athlete_id) {
		this.athlete_id = athlete_id;
	}

	public int getM_age() {
		return m_age;
	}

	public void setM_age(int m_age) {
		this.m_age = m_age;
	}

	public String getM_name() {
		return m_name;
	}

	public void setM_name(String m_name) {
		this.m_name = m_name;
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
