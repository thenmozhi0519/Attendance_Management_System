package org.example.attendance_management_system.controller;
import org.example.attendance_management_system.entity.Attendance;
import org.example.attendance_management_system.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping("/{id}/attendance")
    public List<Attendance> getAttendance(@PathVariable Long id) {
        return attendanceService.getStudentAttendance(id);
    }
}
