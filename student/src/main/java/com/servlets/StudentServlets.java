package com.servlets;

import java.io.IOException;
import com.student.StudentModel;
import com.student.dao.StudentDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlets")
public class StudentServlets extends HttpServlet {

	private static final long serialVersionUID = 1;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String course = request.getParameter("course");

		StudentModel student = new StudentModel();
		student.setName(name);
		student.setEmail(email);
		student.setCourse(course);

		StudentDAO dao = new StudentDAO();
		dao.insertStudent(student);

		RequestDispatcher rs = request.getRequestDispatcher("NewFile.jsp");
		rs.forward(request, response);
	}
}
