package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;


public class Course {
    private static int courseId=1;
    private final String courseName;
    private final int credits;
    private final int id;
public Course(String courseName , int credits){
        this.id=courseId++;
        this.courseName=courseName;
        this.credits=credits;
    }
}