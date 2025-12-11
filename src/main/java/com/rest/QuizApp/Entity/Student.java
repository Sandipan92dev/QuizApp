package com.rest.QuizApp.Entity;

//import com.fasterxml.jackson.annotation.JsonInclude;
//import com.fasterxml.jackson.annotation.JsonInclude.Include;

import jakarta.persistence.Column;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@Table(name ="student_db")
@NoArgsConstructor
@AllArgsConstructor
//@JsonInclude(value=Include.NON_EMPTY)
public class Student {
	@Id
	@Column(name="id")
	@GeneratedValue
	private int id;
	
	@Column(name="st_makrs")
	private int mark;
	
	@Column(name ="name")
	private String name;
	
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getMark() {
		return mark;
	}


	public void setMark(int mark) {
		this.mark = mark;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", mark=" + mark + ", name=" + name + "]";
	}


	
	
}
 
