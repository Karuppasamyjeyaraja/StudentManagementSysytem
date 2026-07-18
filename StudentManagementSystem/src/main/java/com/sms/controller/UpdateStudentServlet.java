package com.sms.controller;

import java.io.IOException;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");
        double marks = Double.parseDouble(request.getParameter("marks"));

        Student student = new Student();

        student.setStudentId(studentId);
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setCourse(course);
        student.setMarks(marks);

        StudentDAO dao = new StudentDAO();

        boolean result = dao.updateStudent(student);

        if (result) {
            response.sendRedirect("viewStudents");
        } else {
            response.sendRedirect("error.jsp");
        }
    }
}