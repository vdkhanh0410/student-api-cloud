package com.example.studentapi.repository;

import com.example.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Spring Data JPA đã cung cấp sẵn các hàm CRUD như findAll(), findById(), save(), deleteById()...
    // Không cần viết thêm code SQL thủ công!
}
