package com.harman.studentmanagementapi.repository;

import com.harman.studentmanagementapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
