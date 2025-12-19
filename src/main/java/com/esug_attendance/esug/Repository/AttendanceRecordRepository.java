package com.esug_attendance.esug.Repository;

import com.esug_attendance.esug.Entity.AttendanceRecord;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {
    boolean existsByStudent_IdAndSession_Id(Long studentId, Long sessionId);
}
