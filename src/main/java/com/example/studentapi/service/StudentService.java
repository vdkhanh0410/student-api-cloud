package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Lấy danh sách sinh viên
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 2. Thêm mới sinh viên
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // 3. Lấy thông tin sinh viên theo ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // 4. Cập nhật thông tin sinh viên
    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> studentOptional = studentRepository.findById(id);
        if (studentOptional.isPresent()) {
            Student existingStudent = studentOptional.get();
            existingStudent.setFullName(studentDetails.getFullName());
            existingStudent.setEmail(studentDetails.getEmail());
            existingStudent.setMajor(studentDetails.getMajor());
            existingStudent.setGpa(studentDetails.getGpa());
            return studentRepository.save(existingStudent);
        }
        return null; // Hoặc ném Exception tùy thiết kế
    }

    // 5. Xóa sinh viên
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
