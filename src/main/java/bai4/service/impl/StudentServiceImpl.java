package bai4.service.impl;

import bai4.entity.Student;
import bai4.exception.StudentNotFoundException;
import bai4.service.StudentService;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final List<Student> students = new ArrayList<>();
    private Long currentId = 1L;

    @Override
    public List<Student> getAllStudents() {

        return students;
    }

    @Override
    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {

                    log.warn("Không tìm thấy Student với id = {}", id);

                    return new StudentNotFoundException(
                            "Không tìm thấy Student với id = " + id
                    );
                });
    }

    @Override
    public Student addStudent(Student student) {
        student.setId(currentId++);
        students.add(student);
        return student;
    }

    @Override
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(updatedStudent.getStudentCode());
        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setMajor(updatedStudent.getMajor());
        existingStudent.setGpa(updatedStudent.getGpa());

        return existingStudent;
    }

    @Override
    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        students.remove(existingStudent);
    }
}