package com.example.demo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainAppXML {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student student = (Student) context.getBean("student");
        student.display();

        context.close(); 
    }
}