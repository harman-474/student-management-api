package com.harman.studentmanagementapi.controller;

import com.harman.studentmanagementapi.entity.Attendance;
import com.harman.studentmanagementapi.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {
        return service.getAllAttendance();
    }

    @PostMapping
    public Attendance saveAttendance(@RequestBody Attendance attendance) {
        return service.saveAttendance(attendance);
    }

    @DeleteMapping("/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        service.deleteAttendance(id);
        return "Attendance deleted successfully.";
    }
}