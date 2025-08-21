package com.funfit.model;

public class Participant {
	private int id;
	private String name;
	private int age;
	private String email;
	private String batchId;
	
	public Participant(String name, int age, String email, String batchId) {
		this.name = name;
		this.age = age;
		this.email = email;
		this.batchId = batchId;
	}
	
	public Participant(int id, String name, int age, String email, String batchId) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.email = email;
		this.batchId = batchId;
	}


	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getEmail() {
		return email;
	}

	public String getBatchId() {
		return batchId;
	}
}
