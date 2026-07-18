package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sms.model.Student;
import com.sms.util.DBConnection;

public class StudentDAO {
	public boolean addStudent(Student student) {

	    boolean result = false;

	    String sql =
	        "INSERT INTO student(name,email,phone,course,marks) VALUES(?,?,?,?,?)";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql);
	    ) {

	        ps.setString(1, student.getName());
	        ps.setString(2, student.getEmail());
	        ps.setString(3, student.getPhone());
	        ps.setString(4, student.getCourse());
	        ps.setDouble(5, student.getMarks());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            result = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}

	public List<Student> getAllStudents() {
		 List<Student> list = new ArrayList<>();

		    String sql = "SELECT * FROM student";

		    try (
		        Connection con = DBConnection.getConnection();
		        PreparedStatement ps = con.prepareStatement(sql);
		        ResultSet rs = ps.executeQuery();
		    ) {

		        while (rs.next()) {

		            Student student = new Student();

		            student.setStudentId(rs.getInt("student_id"));
		            student.setName(rs.getString("name"));
		            student.setEmail(rs.getString("email"));
		            student.setPhone(rs.getString("phone"));
		            student.setCourse(rs.getString("course"));
		            student.setMarks(rs.getDouble("marks"));

		            list.add(student);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return list;
		}
	public Student getStudentById(int id) {

	    Student student = null;

	    String sql = "SELECT * FROM student WHERE student_id = ?";

	    try (
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(sql);
	    ) {

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            student = new Student();

	            student.setStudentId(rs.getInt("student_id"));
	            student.setName(rs.getString("name"));
	            student.setEmail(rs.getString("email"));
	            student.setPhone(rs.getString("phone"));
	            student.setCourse(rs.getString("course"));
	            student.setMarks(rs.getDouble("marks"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return student;
	}

	public boolean updateStudent(Student student) {

	    boolean result = false;

	    String sql = "UPDATE student SET name=?, email=?, phone=?, course=?, marks=? WHERE student_id=?";

	    try (
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(sql);
	    ) {

	        ps.setString(1, student.getName());
	        ps.setString(2, student.getEmail());
	        ps.setString(3, student.getPhone());
	        ps.setString(4, student.getCourse());
	        ps.setDouble(5, student.getMarks());
	        ps.setInt(6, student.getStudentId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            result = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}
	public boolean deleteStudent(int id) {

	    boolean result = false;

	    String sql = "DELETE FROM student WHERE student_id=?";

	    try (
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(sql);
	    ) {

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            result = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}
	}

