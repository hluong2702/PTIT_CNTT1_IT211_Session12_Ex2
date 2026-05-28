package org.example.ptit_cntt1_it211_session12_ex2.service;

import org.example.ptit_cntt1_it211_session12_ex2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public synchronized List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public synchronized Course getCourseById(Long id) {
        return findCourseById(id);
    }

    public synchronized Course createCourse(Course course) {
        course.setId(nextId.getAndIncrement());
        courses.add(course);
        logger.info("Created course successfully: id={}, courseName={}", course.getId(), course.getCourseName());
        return course;
    }

    public synchronized Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = findCourseById(id);
        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());
        logger.info("Updated course successfully: id={}, courseName={}", id, existingCourse.getCourseName());
        return existingCourse;
    }

    public synchronized void deleteCourse(Long id) {
        Course course = findCourseById(id);
        courses.remove(course);
    }

    private Course findCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("Course not found with id={}", id);
                    return new RuntimeException("Course not found with id: " + id);
                });
    }
}
