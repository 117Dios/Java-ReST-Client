package com.company.software.dto;

import java.util.Objects;

public class LocationDto {

	private Integer id;
	private String name;
	private Float temperature;
	
	public LocationDto() {
		super();
	}

	public LocationDto(String name, Float temperature) {
		super();
		this.name = name;
		this.temperature = temperature;
	}

	public LocationDto(Integer id, String name, Float temperature) {
		super();
		this.id = id;
		this.name = name;
		this.temperature = temperature;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Float getTemperature() {
		return temperature;
	}

	public void setTemperature(Float temperature) {
		this.temperature = temperature;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LocationDto other = (LocationDto) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", name=" + name + ", temperature=" + temperature + "]";
	}
	
}
