package org.example.attendance_management_system.controller;


import org.example.attendance_management_system.entity.Attendance;
import org.example.attendance_management_system.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/attendance")
    public Attendance markAttendance(
            @RequestParam Long studentId,
            @RequestParam Long facultyId,
            @RequestBody Attendance attendance) {

        return attendanceService.markAttendance(studentId, facultyId, attendance);
    }
}
