package org.example.attendance_management_system.service;

import org.example.attendance_management_system.entity.Attendance;
import org.example.attendance_management_system.entity.Faculty;
import org.example.attendance_management_system.entity.Student;
import org.example.attendance_management_system.repository.AttendanceRepository;
import org.example.attendance_management_system.repository.FacultyRepository;
import org.example.attendance_management_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    public List<Attendance> getStudentAttendance(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    public Attendance markAttendance(Long studentId, Long facultyId, Attendance attendance) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        attendance.setStudent(student);
        attendance.setFaculty(faculty);

        return attendanceRepository.save(attendance);
    }
}
