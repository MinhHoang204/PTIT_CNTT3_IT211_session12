package bai2.controller;

import bai2.entity.Course;
import bai2.service.CourseService;
import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        log.info("GET request -> /api/courses");

        return ResponseEntity.ok(
                courseService.getAllCourses()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(
            @PathVariable Long id
    ) {
        log.info("GET request -> /api/courses/{}", id);
        try {
            return ResponseEntity.ok(
                    courseService.getCourseById(id)
            );

        } catch (RuntimeException ex) {
            log.error("Lỗi khi lấy Course theo ID: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(
            @RequestBody Course course
    ) {

        log.info("POST request -> /api/courses");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCourse(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        log.info("PUT request -> /api/courses/{}", id);
        try {
            return ResponseEntity.ok(
                    courseService.updateCourse(id, course)
            );
        } catch (RuntimeException ex) {
            log.error("Lỗi khi cập nhật Course: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(
            @PathVariable Long id
    ) {
        log.info("DELETE request -> /api/courses/{}", id);
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            log.error("Lỗi khi xóa Course: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }
}