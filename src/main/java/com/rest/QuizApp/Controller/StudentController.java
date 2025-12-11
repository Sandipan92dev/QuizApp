package com.rest.QuizApp.Controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rest.QuizApp.Entity.Student;
import com.rest.QuizApp.Service.StudentService;


@RestController
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	private Student student;
	
	
	@GetMapping("/fetch")
	public List<Student> fetchController(){
		return studentService.fetchAll();
	}
	
	
	@GetMapping("/fetch/{id}")
	public List<Student> fetchDetilsById (@PathVariable int id) {
		return studentService.getDetailsById(id);
	}
	
	
	@PostMapping("/addStudent")
	public Student postDetails(@RequestBody Student student) { // Student void
		
		//System.out.println(student); return studentService.saveDetails(student);
		 //return studentService.saveDetails(student);
        System.out.println(student.toString());
		return studentService.saveDetails(student);
	}
	
	
//	@PutMapping("/updateStudent")
//	public Student updateStudentDetails(@RequestBody Student student) { // update Student  
//		return studentService.updateDetails(student);
//	}
	
	
	@PutMapping("/updateStudentt/{id}")
	public List<Student> updateStudent(@PathVariable int id) { // update Student  
		return studentService.updateStudentDetailsById(id);
	}
	
	
}
