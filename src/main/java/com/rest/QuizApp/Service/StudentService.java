package com.rest.QuizApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.rest.QuizApp.Entity.Student;
import com.rest.QuizApp.Repository.StudentRepo;


@Service
//@Controller
public class StudentService {
	
	@Autowired
	private StudentRepo studentRepo;

	public Student  saveDetails(Student student) {  // Student void
//		System.out.println(student);
		return studentRepo.save(student);
		
	}
	
//	public Student save(Student student) {
//		return studentRepo.save(student);
//		
//	}
	
	public List<Student> fetchAll(){
		return studentRepo.fetchAllFromCustom();
	}
	
//	findOne	
	public List<Student> getDetailsById(int id) {
		return studentRepo.getAllUserById(id);
	}


//	public Student updateDetails(Student student) { 
//		Student updateStudent = studentRepo.findById(student.getId()).orElse(null);
//		if(updateStudent!=null) {
//			updateStudent.setMark(student.getMark());
//			updateStudent.setName(student.getName());
//			studentRepo.save(updateStudent);
//			return updateStudent;
//		}
//		return null;
//	}
	

	
	public List<Student> updateStudentDetailsById(int id){
		return  studentRepo.updateStudentDetailsByIdRepo(id);
	}

}
