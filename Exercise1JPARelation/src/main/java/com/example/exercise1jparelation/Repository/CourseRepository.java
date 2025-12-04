package com.example.exercise1jparelation.Repository;

import com.example.exercise1jparelation.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course ,Integer> {
    Course findCourseById(Integer id);
}
