package com.codecamp.StudentApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.codecamp.StudentApp.model.Student;
import com.codecamp.StudentApp.repo.StudentRepo;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentRepo repo;

	// INSERT OPERATIONS

	// Insert Single Student
	@PostMapping
	public Student insertStudent(@RequestBody Student student) {
		return repo.save(student);
	}

	// Insert List of Students
	@PostMapping("/insertListOfStudent")
	public List<Student> insertListOfStudent(@RequestBody List<Student> students) {
		return repo.saveAll(students);
	}

	// 2️ GET OPERATIONS

	@GetMapping
	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	// Get by ID
	@GetMapping("/id/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		return repo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
	}

	// Get by Name
	@GetMapping("/name/{name}")
	public List<Student> getStudentByName(@PathVariable String name) {
		List<Student> students = repo.findByName(name);
		if (students.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
		}
		return students;
	}

	// 3️ UPDATE OPERATIONS

	// Update by ID
	@PutMapping("/updateById/{id}")
	public Student updateStudentById(@PathVariable Integer id, @RequestBody Student updatedStudent) {

		Student student = getStudentById(id);

		student.setName(updatedStudent.getName());
		student.setEmail(updatedStudent.getEmail());
		student.setPhone(updatedStudent.getPhone());
		student.setCourse(updatedStudent.getCourse());

		return repo.save(student);
	}

	// Update by Email
	@PutMapping("/updateByEmail/{email}")
	public Student updateStudentByEmail(@PathVariable String email, @RequestBody Student updatedStudent) {

		Student student = repo.findByEmail(email)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

		student.setName(updatedStudent.getName());
		student.setCourse(updatedStudent.getCourse());
		student.setPhone(updatedStudent.getPhone());

		return repo.save(student);
	}

	// Update by Phone
	@PutMapping("/updateByPhone/{phone}")
	public Student updateStudentByPhone(@PathVariable String phone, @RequestBody Student updatedStudent) {

		Student student = repo.findByPhone(phone)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

		student.setName(updatedStudent.getName());
		student.setEmail(updatedStudent.getEmail());
		student.setCourse(updatedStudent.getCourse());

		return repo.save(student);
	}

	// 4️ DELETE OPERATIONS

	// Delete by ID
	@DeleteMapping("/deleteById/{id}")
	public String deleteStudentById(@PathVariable Integer id) {

		if (!repo.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
		}

		repo.deleteById(id);
		return "Student deleted successfully";
	}

	// Delete by Email
	@DeleteMapping("/deleteByEmail/{email}")
	public String deleteStudentByEmail(@PathVariable String email) {

		Student student = repo.findByEmail(email)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

		repo.delete(student);
		return "Student deleted successfully";
	}

	// Delete by Phone
	@DeleteMapping("/deleteByPhone/{phone}")
	public String deleteStudentByPhone(@PathVariable String phone) {

		Student student = repo.findByPhone(phone)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

		repo.delete(student);
		return "Student deleted successfully";
	}
}
