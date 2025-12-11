package com.rest.QuizApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.BindParam;

import com.rest.QuizApp.Entity.Student;

public interface StudentRepo extends JpaRepository<Student,Integer> {  // class name of the entity and data type of primary key
	
	@Query(value ="Select s from Student s")
	public List<Student> fetchAllFromCustom();
	
	

	
//	@Modifying
//	@Query("update Student_DB s set s.name = name ,s.ST_Makrs=mark where u.id=id")
//	public List<Student> FetchOneData(@Param("mark") String mark, @Param("name") String name, @Param("id") int id);
	
	@Query("Select s from Student s Where s.id=:n")
	public List<Student>getAllUserById(@Param("n")int id);


	@Modifying
	@Query("update Student s set s.name = name Where s.id=:n")
	public List<Student> updateStudentDetailsByIdRepo(@Param("n")int id);
	
//	@Modifying
//	@Query("update Student s set s.name = name ,s.st_makrs=mark where s.id=:n")
//	@Query("Select s from Student s Where s.id=:n")
//	public List<Student> updateStudentDetailsByIdRepo(@Param("n")int id);
	
}


//@Query(value ="Insert into tabke_name ")

//@Query(value = "insert into Student_DB (ST_Makrs, Name) values (mark, name);", nativeQuery = true)
//void save(@Param("mark") String mark, @Param("name") String name);

//@Query(value ="Select s from Student s")
//public List<Student> fetchAllFromCustom();