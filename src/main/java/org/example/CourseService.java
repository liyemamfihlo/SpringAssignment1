package org.example;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    // Using ArrayList as per assignment requirements
    private final List<Course> courseList = new ArrayList<>();

    // Constructor initializes with default courses
    public CourseService() {
        // 2 Foundation Courses
        courseList.add(new Course("CSC101", "Introduction to Computer Science", "Foundation"));
        courseList.add(new Course("CSC102", "Computer Architecture", "Foundation"));

        // 5 Undergraduate Courses
        courseList.add(new Course("CSC201", "Object-Oriented Programming", "Undergraduate"));
        courseList.add(new Course("CSC202", "Data Structures and Algorithms", "Undergraduate"));
        courseList.add(new Course("CSC203", "Database Systems", "Undergraduate"));
        courseList.add(new Course("CSC204", "Operating Systems", "Undergraduate"));
        courseList.add(new Course("CSC205", "Software Engineering", "Undergraduate"));

        // 4 Honours Courses
        courseList.add(new Course("CSC301", "Advanced Machine Learning", "Honours"));
        courseList.add(new Course("CSC302", "Cyber Security", "Honours"));
        courseList.add(new Course("CSC303", "Distributed Systems", "Honours"));
        courseList.add(new Course("CSC304", "Research Methodology", "Honours"));
    }

    // READ ALL - Get all courses
    public List<Course> getAllCourses() {
        return courseList;
    }

    // READ ONE - Get course by code
    public Course getCourseByCode(String code) {
        for (Course course : courseList) {
            if (course.getCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        return null;
    }

    // CREATE - Add a new course
    public Course addCourse(Course course) throws DuplicateCourseException {
        // Check if course code already exists
        if (getCourseByCode(course.getCode()) != null) {
            throw new DuplicateCourseException("Course with code " + course.getCode() + " already exists");
        }
        courseList.add(course);
        return course;
    }

    // UPDATE - Update an existing course
    public Course updateCourse(String code, Course updatedCourse) throws CourseNotFoundException {
        for (int i = 0; i < courseList.size(); i++) {
            Course existingCourse = courseList.get(i);
            if (existingCourse.getCode().equalsIgnoreCase(code)) {
                // Keep the original code, update other fields
                updatedCourse.setCode(code);
                courseList.set(i, updatedCourse);
                return updatedCourse;
            }
        }
        throw new CourseNotFoundException("Course with code " + code + " not found");
    }

    // DELETE - Remove a course
    public void deleteCourse(String code) throws CourseNotFoundException {
        Course courseToRemove = null;
        for (Course course : courseList) {
            if (course.getCode().equalsIgnoreCase(code)) {
                courseToRemove = course;
                break;
            }
        }
        if (courseToRemove == null) {
            throw new CourseNotFoundException("Course with code " + code + " not found");
        }
        courseList.remove(courseToRemove);
    }
}

