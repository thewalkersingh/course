package com.course.main.repository;

import com.course.main.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
	
	Course findByName(String name);
	
	Course findByInstructor(String instructor);
	
}