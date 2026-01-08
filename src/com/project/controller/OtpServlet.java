package com.project.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.project.daoImplementation.model.UserImpl;
import com.project.daoInterface.UserInterface;

/**
 * Servlet implementation class OtpServlet
 */
@WebServlet("/OtpServlet")
public class OtpServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OtpServlet() {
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
		
		PrintWriter out = response.getWriter();
		String otpfinger=request.getParameter("otpfinger");
		 HttpSession otpsession=request.getSession();
  	   String otp=(String)otpsession.getAttribute("otp");
  	   long time=(Long)otpsession.getAttribute("time");
  	   long curr=System.currentTimeMillis();
  	   long diff=curr-time;
  	 DateTimeFormatter dateFormat =  DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    LocalDateTime now = LocalDateTime.now();
	    UserInterface u=new UserImpl();
	    System.out.println("Max Date:::: "+u.getMaxDate());
	    System.out.println("System Date::::"+dateFormat.format(now));
  	  
  	  if(diff<300000)
  	  {
  		  if(otpfinger.equals(otp))
  		  {	    if(u.getMaxDate().equals(dateFormat.format(now)))
  	    {
 			  System.out.println("Match OTP");
   			  request.setAttribute("msg", "OTP Match Successfully");
   			  request.getRequestDispatcher("vote.jsp").forward(request, response);
  	    }
  	    else
  	    {
  	    	 request.setAttribute("msg", "OOps Today is  not voting day!!!");
  	    	//out.println("<script>alert(\"Today is not voting date !!\");</script>");
			  request.getRequestDispatcher("login.jsp").forward(request, response);
			  
  	    }
  			  
  			 // System.out.println("Match OTP");
  			 // request.setAttribute("msg", "OTP Match Successfully");
  			  //request.getRequestDispatcher("vote.jsp").forward(request, response);
  		  }else{
  			 request.setAttribute("msg", "please enter correct OTP");
 			  request.getRequestDispatcher("matchOtp.jsp").forward(request, response);
  		  }
  	  }else{
  		  request.setAttribute("msg", "OTP Session time out");
			  request.getRequestDispatcher("login.jsp").forward(request, response);
  	  }
  	  
	}

}
