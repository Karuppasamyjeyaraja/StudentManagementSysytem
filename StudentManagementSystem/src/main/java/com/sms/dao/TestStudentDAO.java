package com.sms.dao;

import com.sms.model.Student;

public class TestStudentDAO {
	public static void main(String[] args) {
		Student student = new Student();

		student.setName("Tony");
		student.setEmail("tony@gmail.com");
		student.setPhone("9999999999");
		student.setCourse("Java");
		student.setMarks(98.5);

		StudentDAO dao = new StudentDAO();

		System.out.println(dao.addStudent(student));
	}

}
