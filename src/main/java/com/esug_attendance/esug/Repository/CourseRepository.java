package com.esug_attendance.esug.Repository;

import com.esug_attendance.esug.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course,Long> {
    List<Course> findByLecturer_id(Long lecturerId);
}
