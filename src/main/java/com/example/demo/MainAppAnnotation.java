package com.example.demo;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAppAnnotation {

    public static void main(String[] args) {

        AbstractApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);

        student.setCourse("AI");
        student.setYear(3);

        student.display();

        context.close(); 
    }
}