package org.example.attendance_management_system.repository;

import org.example.attendance_management_system.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
}
