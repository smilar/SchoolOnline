package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class Teacher extends User{
    private String department;
    private List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department){
        super(id,name, email);
        this.department= department;
        this.coursesTaught= new ArrayList<>();
    }

    public String getRole(){
        return "Teacher";
    }


    public String getDepartment(){
        return department;
    }

    public void setId(String department) {
        this.department = department;
    }

    public void assignCourse(Course course){
      if(course == null){
        throw new IllegalArgumentException("Course can not be null");
      }

      if(!coursesTaught.contains(course)){
        coursesTaught.add(course);
      }
    }


    public boolean removeCourse(String courseId){
        if(courseId== null){
            return false;
        }
        return coursesTaught.removeIf(c -> courseId.equalsIgnoreCase(c.getCourseId()));
    }

    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

 
    


  @Override
    public String toString() {
        return String.format("User{id='%s', name='%s', email=%s, department=%s}", 
                 getRole(), getId(), getName(), getEmail(), getDepartment());
    }

 /* @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    User user = (User) o;
    return Objects.equals(id, user.id);
}

@Override
public int hashCode() {
    return Objects.hash(id);
}
   */

}