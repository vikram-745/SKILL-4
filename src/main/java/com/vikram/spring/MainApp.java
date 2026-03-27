package com.vikram.spring;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

public static void main(String[] args){

ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

Student s = (Student) context.getBean("student");

SessionFactory factory = (SessionFactory) context.getBean("sessionFactory");

Session session = factory.openSession();
session.beginTransaction();

session.save(s);

session.getTransaction().commit();
session.close();

s.display();
}
}