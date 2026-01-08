package com.project.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.daoImplementation.model.UserImpl;
import com.project.daoInterface.UserInterface;

/**
 * Servlet implementation class VotingDateServlet
 */
@WebServlet("/VotingDateServlet")
public class VotingDateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VotingDateServlet() {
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
		String votedate=request.getParameter("votedate");
		System.out.println("Date:::::"+votedate);
		UserInterface u=new UserImpl();
		int a=u.getvoteDate(votedate);
		if(a>0)
		{
			request.setAttribute("msg", " Date upload successfull" );	
			request.getRequestDispatcher("VotingDate.jsp").forward(request, response);
		}
		else
		{
			request.setAttribute("msg", " Date upload unsuccessfull" );	
			request.getRequestDispatcher("VotingDate.jsp").forward(request, response);
		}
	}

}
