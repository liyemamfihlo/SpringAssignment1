package org.example;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    // Constructor Injection (Best Practice)
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // ============== READ OPERATIONS ==============

    // READ ALL - Get all courses
    // GET http://localhost:8080/courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // READ ONE - Get course by code
    // GET http://localhost:8080/courses/CSC101
    @GetMapping("/{code}")
    public ResponseEntity<?> getCourseByCode(@PathVariable String code) throws CourseNotFoundException {
        Course course = courseService.getCourseByCode(code);
        if (course == null) {
            throw new CourseNotFoundException("Course with code " + code + " not found");
        }
        return ResponseEntity.ok(course);
    }

    // ============== CREATE OPERATION ==============

    // CREATE - Add a new course
    // POST http://localhost:8080/courses
    // Request Body (JSON):
    // {
    //     "code": "CSC400",
    //     "name": "Cloud Computing",
    //     "category": "Honours"
    // }
    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course) throws DuplicateCourseException {
        Course createdCourse = courseService.addCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
    }

    // ============== UPDATE OPERATION ==============

    // UPDATE - Update an existing course
    // PUT http://localhost:8080/courses/CSC101
    // Request Body (JSON):
    // {
    //     "name": "Intro to CS Updated",
    //     "category": "Foundation"
    // }
    @PutMapping("/{code}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable String code,
            @Valid @RequestBody Course course) throws CourseNotFoundException {
        Course updatedCourse = courseService.updateCourse(code, course);
        return ResponseEntity.ok(updatedCourse);
    }

    // ============== DELETE OPERATION ==============

    // DELETE - Remove a course
    // DELETE http://localhost:8080/courses/CSC101
    @DeleteMapping("/{code}")
    public ResponseEntity<String> deleteCourse(@PathVariable String code) throws CourseNotFoundException {
        courseService.deleteCourse(code);
        return ResponseEntity.ok("Course with code " + code + " has been deleted successfully");
    }
}