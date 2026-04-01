package com.university.courseapp;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
	  private List<Course> courseList = new ArrayList<>();
	    private int idCounter = 1;

	    public Course addCourse(Course course) {
	        course.setCourseId(idCounter++);
	        courseList.add(course);
	        return course;
	    }

	    public List<Course> getAllCourses() {
	        return courseList;
	    }

	    public Course getCourseById(int id) {
	        for (Course c : courseList) {
	            if (c.getCourseId() == id) {
	                return c;
	            }
	        }
	        return null;
	    }

	    public Course updateCourse(int id, Course updatedCourse) {
	        for (Course c : courseList) {
	            if (c.getCourseId() == id) {
	                c.setTitle(updatedCourse.getTitle());
	                c.setDuration(updatedCourse.getDuration());
	                c.setFee(updatedCourse.getFee());
	                return c;
	            }
	        }
	        return null;
	    }

	    public boolean deleteCourse(int id) {
	        return courseList.removeIf(c -> c.getCourseId() == id);
	    }

	    public List<Course> searchByTitle(String title) {
	        List<Course> result = new ArrayList<>();
	        for (Course c : courseList) {
	            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

}
