package com.codecamp.StudentApp.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codecamp.StudentApp.model.*;

public interface StudentRepo extends JpaRepository<Student, Integer> {
	 List<Student> findByName(String name);

	    Optional<Student> findByEmail(String email);

	    Optional<Student> findByPhone(String phone);

	    void deleteByEmail(String email);

	    void deleteByPhone(String phone);
}
