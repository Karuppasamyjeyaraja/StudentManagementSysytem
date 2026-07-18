package com.sms.controller;

import java.io.IOException;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editStudent")
public class EditStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get student id from URL
        int id = Integer.parseInt(request.getParameter("id"));

        // Create DAO object
        StudentDAO dao = new StudentDAO();

        // Fetch student by id
        Student student = dao.getStudentById(id);

        // Send student object to JSP
        request.setAttribute("student", student);

        // Forward to editStudent.jsp
        RequestDispatcher rd = request.getRequestDispatcher("editStudent.jsp");
        rd.forward(request, response);
    }
}