package bai2.service.impl;

import bai2.entity.Course;
import com.example.courseapi.exception.ResourceNotFoundException;
import com.example.courseapi.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CourseServiceImpl implements CourseService {
    private final List<Course> courses = new ArrayList<>();
    private Long currentId = 1L;
    @Override
    public List<Course> getAllCourses() {
        return courses;
    }

    @Override
    public Course getCourseById(Long id) {
        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
        if(course == null) {
            log.warn("Không tìm thấy Course với id = {}", id);
            throw new ResourceNotFoundException(
                    "Không tìm thấy khóa học với id = " + id
            );
        }

        return course;
    }

    @Override
    public Course createCourse(Course course) {
        course.setId(currentId++);
        courses.add(course);
        log.info("Tạo mới Course thành công: {}", course);
        return course;
    }

    @Override
    public Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = getCourseById(id);

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());

        log.info("Cập nhật Course thành công: {}", existingCourse);
        return existingCourse;
    }

    @Override
    public void deleteCourse(Long id) {
        Course existingCourse = getCourseById(id);
        courses.remove(existingCourse);
        log.info("Xóa Course thành công với id = {}", id);
    }
}