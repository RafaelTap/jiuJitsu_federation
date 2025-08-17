package com.edu.rafael.jj_federation.model.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "team_leader")
public class TeamLeader {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int leader_id;
	// relationship: one to one |done
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "team_id")
	private Team team_id;
	// relationship: one to one | done
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "maleAthlete_id")
	private MaleAthlete maleAthlete_id;
	// relationship: one to one | done
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "femaleAthlete_id")
	private FemaleAthlete femaleAthlete_id;
	/*
	 * the name of team leader needs to be only one, so, only one male name or
	 * female name. is necessary create a code indicating the null value in data
	 * base (show "none").
	 */

	public TeamLeader() {
		super();
	}

	public int getLeader_id() {
		return leader_id;
	}

	public void setLeader_id(int leader_id) {
		this.leader_id = leader_id;
	}

	public Team getTeam() {
		return team_id;
	}

	public void setTeam(Team team) {
		this.team_id = team;
	}

	public MaleAthlete getMaleAthlete() {
		return maleAthlete_id;
	}

	public void setMaleAthlete(MaleAthlete maleAthlete) {
		this.maleAthlete_id = maleAthlete;
	}

	public FemaleAthlete getFemaleAthlete() {
		return femaleAthlete_id;
	}

	public void setFemaleAthlete(FemaleAthlete femaleAthlete) {
		this.femaleAthlete_id = femaleAthlete;
	}

}