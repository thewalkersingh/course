package com.course.main.service;

import com.course.main.dto.CourseDto;
import com.course.main.model.Course;
import com.course.main.repository.CourseRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

public class CourseServiceTest {
	
	private final CourseRepository courseRepository = Mockito.mock(CourseRepository.class);
	
	@Test
	void shouldTestGetAllCourses() {
		CourseService courseService = new CourseService(courseRepository);
		List<Course> courses = List.of(new Course(), new Course());
		Mockito.when(courseRepository.findAll()).thenReturn(courses);
		List<Course> result = courseService.getAllCourses();
		Assertions.assertEquals(2, result.size());
	}
	
	@Test
	void shouldTestCreateCourse() {
		CourseService courseService = new CourseService(courseRepository);
		CourseDto courseDto = new CourseDto();
		courseDto.setName("Java");
		courseDto.setDescription("Java course");
		courseDto.setInstructor("John Doe");
		courseDto.setAmount(1000L);
		courseDto.setCourseMaterial(List.of());
		
		courseService.createCourse(courseDto);
		Mockito.verify(courseRepository)
				 .save(Mockito.any(Course.class));
	}
	
	@Test
	void shouldTestDeleteCourse() {
		CourseService courseService = new CourseService(courseRepository);
		Long id = 1L;
		courseService.deleteCourse(id);
		Mockito.verify(courseRepository).deleteById(id);
	}
	
	@Test
	void shouldTestUpdateCourse() {
		CourseService courseService = new CourseService(courseRepository);
		Long id = 1L;
		CourseDto courseDto = new CourseDto();
		courseDto.setName("Java");
		courseDto.setDescription("Java course");
		courseDto.setInstructor("John Doe");
		courseDto.setAmount(1000L);
		courseDto.setCourseMaterial(List.of());
		
		Course course = new Course();
		course.setId(id);
		course.setName("Old Java");
		course.setDescription("Old Java course");
		course.setInstructor("Old John Doe");
		course.setAmount(500L);
		
		Mockito.when(courseRepository.findById(id)).thenReturn(java.util.Optional.of(course));
		
		courseService.updateCourse(id, courseDto);
		
		Assertions.assertEquals(courseDto.getName(), course.getName());
		Assertions.assertEquals(courseDto.getDescription(), course.getDescription());
		Assertions.assertEquals(courseDto.getInstructor(), course.getInstructor());
		Assertions.assertEquals(courseDto.getAmount(), course.getAmount());
	}
	
	@Test
	public void shouldTestGetCourseById() {
		CourseService courseService = new CourseService(courseRepository);
		Long id = 1L;
		Long amount = 3543L;
		
		Course course = new Course();
		course.setId(id);
		course.setAmount(amount);
		
		Mockito.when(courseRepository.findById(id)).thenReturn(java.util.Optional.of(course));
		
		Long result = courseService.getCourseById(id).getAmount();
		Assertions.assertEquals(amount, result);
	}
	
	@Test
	public void shouldTestGetCourseByInstructor() {
		CourseService courseService = new CourseService(courseRepository);
		String instructor = "John Doe";
		Course course = new Course();
		course.setInstructor(instructor);
		Mockito.when(courseRepository.findByInstructor(instructor)).thenReturn(course);
		
		String result = courseService.getCourseByInstructor(instructor).getInstructor();
		Assertions.assertEquals(instructor, result);
	}
	
	@Test
	public void shouldTestGetCourseByName() {
		CourseService courseService = new CourseService(courseRepository);
		String name = "Java";
		Long amount = 3543L;
		
		Course course = new Course();
		course.setName(name);
		course.setAmount(amount);
		
		Mockito.when(courseRepository.findByName(name)).thenReturn(course);
		
		Long result = courseService.getCourseByName(name).getAmount();
		Assertions.assertEquals(amount, result);
	}
	
}