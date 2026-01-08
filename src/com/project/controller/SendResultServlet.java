package com.project.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.bean.CandidateBean;
import com.project.bean.Register;
import com.project.daoImplementation.model.UserImpl;
import com.project.daoInterface.UserInterface;

import com.project.utility.Util;
import com.sms.gateway.SMS;

/**
 * Servlet implementation class SendResultServlet
 */
@WebServlet("/SendResultServlet")
public class SendResultServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SendResultServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		UserInterface u=new UserImpl();
		ArrayList<CandidateBean> al=u.getResultList();
		ArrayList<Register> al1=u.getMailForAllUser();
		String s="";
	

		
		 
		for(CandidateBean c:al)
		{
			s=s+" Candidate Name:- "+c.getFullname()+" Party:- "+c.getParty()+" Total Vote:- "+c.getId()+"\n";
			System.out.print("Result::: "+s);
			
		
		}
		for(Register r:al1)
		{
			//String mail=r.getEmail();
			String mobileNumber=r.getMobile();
			System.out.println("mobileNumber ==>"+mobileNumber);
	       // SMS.SendResultEmail(mobileNumber,s,"Final Voting Result");
	       
		}
		request.setAttribute("msg", "Result send Successfull" );	
		 request.getRequestDispatcher("electionResult.jsp").forward(request, response);
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}		

}
