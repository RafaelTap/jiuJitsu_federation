package com.edu.rafael.jj_federation.dto.FemaleCategoryDto;

public class FemaleCategoryResponseDTO {

	private String c_name;
	private String weight;
	private int c_age;

	public FemaleCategoryResponseDTO() {
	}

	public FemaleCategoryResponseDTO(String c_name, String weight, int c_age) {
		this.c_name = c_name;
		this.weight = weight;
		this.c_age = c_age;
	}

	public String getC_name() {
		return c_name;
	}

	public void setC_name(String c_name) {
		this.c_name = c_name;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public int getC_age() {
		return c_age;
	}

	public void setC_age(int c_age) {
		this.c_age = c_age;
	}

}
