package com.harman.studentmanagementapi.service;

import com.harman.studentmanagementapi.entity.Student;
import com.harman.studentmanagementapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

import com.harman.studentmanagementapi.exception.StudentNotFoundException;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with id " + id + " not found."));
}

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with id " + id + " not found."));

            existingStudent.setName(updatedStudent.getName());
            existingStudent.setEmail(updatedStudent.getEmail());
            existingStudent.setAge(updatedStudent.getAge());

            return repository.save(existingStudent);
        }

    public void deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with id " + id + " not found."));

        repository.delete(student);
    }

    public Page<Student> getStudents(Pageable pageable) {
        return repository.findAll(pageable);
    }

}