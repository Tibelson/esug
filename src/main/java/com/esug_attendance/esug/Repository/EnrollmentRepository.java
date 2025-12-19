package com.esug_attendance.esug.Repository;

import com.esug_attendance.esug.Entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface  EnrollmentRepository extends JpaRepository<Enrollment,Long> {
    boolean existsByStudent_IdAndCourse_Id(Long student_Id, Long courseId);

    List<Enrollment> findByStudent_Id(Long studentId);

    List<Enrollment> findByCourse(Long courseId);

    Optional<Enrollment> findByStudent_IdAndCourse_Id(Long studentId, Long courseId);
}
