package com.project.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.daoImplementation.model.UserImpl;
import com.project.daoInterface.UserInterface;

/**
 * Servlet implementation class VoteDateServlet
 */
@WebServlet("/VoteDateServlet")
public class VoteDateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VoteDateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		DateTimeFormatter dateFormat =  DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    LocalDateTime now = LocalDateTime.now();
	    UserInterface u=new UserImpl();
	    System.out.println("Max Date:::: "+u.getMaxDate());
	    System.out.println("System Date::::"+dateFormat.format(now));
	    if(u.getMaxDate()==dateFormat.format(now))
	    {
	    	request.setAttribute("msg", "Correct Date");
	    	request.getRequestDispatcher("candidate.jsp").forward(request, response);
	    }
	    else
	    {
	    	request.setAttribute("msg", "incorrect Date");
	    	request.getRequestDispatcher("admin.jsp").forward(request, response);
	    }
	    }
	}


