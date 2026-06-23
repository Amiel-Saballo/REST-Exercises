package com.spring.spring_demo.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.spring_demo.Student;

@RestController
public class SampleRestController {

    private Student myStudent;
    private Student myStudent2;
    
    public SampleRestController(@Qualifier("universityStudent") Student student,
                                @Qualifier("universityStudent") Student student2) {
        myStudent = student;
        myStudent2 = student2;
    }
    
//    public SampleRestController(Student myStudent) {
//        this.myStudent = myStudent;
//    }
    
    @GetMapping("/check")
    public String checkScope() {
        return "myStudent == anotherStudent? " + (myStudent == myStudent2);
    }
    
    @Autowired
    public void setStudent(@Qualifier("elementary") Student student) {
        myStudent = student;
    }

    @GetMapping("/assignment")
    public String getAssignment() {
        return myStudent.getDailyAssignment();
    }
}
