package com.edu.rafael.jj_federation.dto.TeamLeaderDto;

public class TeamLeaderResponseDTO {

	private String team_name;
	private String maleAthlete; // if null " "
	private String FemaleAthlete; // if null " "

	public TeamLeaderResponseDTO() {

	}

	public TeamLeaderResponseDTO(String team_name, String maleAthlete, String femaleAthlete) {
		this.team_name = team_name;
		this.maleAthlete = maleAthlete;
		FemaleAthlete = femaleAthlete;
	}

	public String getTeam_name() {
		return team_name;
	}

	public void setTeam_name(String team_name) {
		this.team_name = team_name;
	}

	public String getMaleAthlete() {
		return maleAthlete;
	}

	public void setMaleAthlete(String maleAthlete) {
		this.maleAthlete = maleAthlete;
	}

	public String getFemaleAthlete() {
		return FemaleAthlete;
	}

	public void setFemaleAthlete(String femaleAthlete) {
		FemaleAthlete = femaleAthlete;
	}

}
