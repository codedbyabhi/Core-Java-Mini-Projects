package com.mini.HospitalEmergencyPatientManagementSystem;

public class Patient {
	private int id;
	private String name;
	private int age;
	private int priority;

	public Patient(int id, String name, int age, int priority) {

		this.id = id;
		this.name = name;
		this.age = age;
		this.priority = priority;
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

	public int getPriority() {
		return priority;
	}

	public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", age=" + age + ", priority=" + priority + "]";
	}
}
