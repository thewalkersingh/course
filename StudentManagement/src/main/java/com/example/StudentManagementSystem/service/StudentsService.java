package com.example.StudentManagementSystem.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.StudentManagementSystem.model.Student;
import com.example.StudentManagementSystem.repository.StudentsDal;

@Service
public class StudentsService {

	private final StudentsDal studentDal;
	
	@Autowired
	public StudentsService(StudentsDal studentsDal) {
		this.studentDal = studentsDal;
	}

	public int increementService(int num) {
		return num+1;
	}

	public int multiplyServiceRate(int num){
		return num * num;
	}

	public boolean TrueOrFalse(boolean result){
		return result;
	}
	
	public List<Student> getStudents(){
		return studentDal.findAll();
	}

	public Student addStudent(Student student) {
		return studentDal.save(student);
	}

	public boolean deleteStudent(int sid) {
		if(studentDal.existsById(sid)) {
			studentDal.deleteById(sid);
			return true;
		}
		return false;
	}

	public Optional<Student> getStudentById(int sid) {
		return studentDal.findById(sid);
	}
}
