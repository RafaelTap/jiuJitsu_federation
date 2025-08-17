package com.edu.rafael.jj_federation.dto.championShipDto;

import java.time.LocalDate;

public class ChampionShipUpdateDTO {

	private Integer championShip_id;
	private String ch_name;
	private LocalDate event_date;

	public ChampionShipUpdateDTO() {

	}

	public ChampionShipUpdateDTO(String ch_name, LocalDate event_date) {
		this.ch_name = ch_name;
		this.event_date = event_date;
	}

	public Integer getChampionShip_id() {
		return championShip_id;
	}

	public void setChampionShip_id(Integer championShip_id) {
		this.championShip_id = championShip_id;
	}

	public String getCh_name() {
		return ch_name;
	}

	public void setCh_name(String ch_name) {
		this.ch_name = ch_name;
	}

	public LocalDate getEvent_date() {
		return event_date;
	}

	public void setEvent_date(LocalDate event_date) {
		this.event_date = event_date;
	}

}
