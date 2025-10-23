package com.codegnan.dto;

public class Student {
	private int id;
	private String name;
	private boolean present;
	public Student(int id, String name, boolean present) {
		super();
		this.id = id;
		this.name = name;
		this.present = present;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isPresent() {
		return present;
	}
	public void setPresent(boolean present) {
		this.present = present;
	}
	public String toString() {
		String stat;
		if(present) {
			stat="Present";
		}
		else {
			stat="Absent";
		}
		return "Student [id="+id+"name="+name+"status"+stat+"]";
		
	}
}
