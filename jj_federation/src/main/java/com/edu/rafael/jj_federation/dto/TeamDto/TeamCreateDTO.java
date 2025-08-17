package com.edu.rafael.jj_federation.dto.TeamDto;

public class TeamCreateDTO {
	
	private String t_name;

	public TeamCreateDTO() {

	}

	public TeamCreateDTO(String t_name) {
		this.t_name = t_name;
	}

	public String getT_name() {
		return t_name;
	}

	public void setT_name(String t_name) {
		this.t_name = t_name;
	}

}
