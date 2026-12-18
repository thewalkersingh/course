package com.course.main.repository;

import com.course.main.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {

	// Spring Data JPA automatically implements this method
	// It generates: SELECT * FROM users WHERE username = ?
	Optional<AppUser> findByUsername(String username);

	// Optional: Check if username exists
	boolean existsByUsername(String username);

	// Optional: Find by email if you add email field
	// Optional<AppUser> findByEmail(String email);

}