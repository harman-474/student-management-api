package com.harman.studentmanagementapi.repository;

import com.harman.studentmanagementapi.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}