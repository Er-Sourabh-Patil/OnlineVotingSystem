<%@page import="com.project.bean.Register"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.project.daoImplementation.model.UserImpl"%>
<%@page import="com.project.daoInterface.UserInterface"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>Result</title>
<!-- for-mobile-apps -->
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="keywords" content="Election Responsive web template, Bootstrap Web Templates, Flat Web Templates, Android Compatible web template, 
Smartphone Compatible web template, free webdesigns for Nokia, Samsung, LG, SonyEricsson, Motorola web design" />
<script type="application/x-javascript"> addEventListener("load", function() { setTimeout(hideURLbar, 0); }, false);
function hideURLbar(){ window.scrollTo(0,1); } </script>
<!-- //for-mobile-apps -->
<link href="css/bootstrap.css" rel='stylesheet' type='text/css' />
<link href='//fonts.googleapis.com/css?family=Raleway:400,100,200,300,500,600,700,800,900' rel='stylesheet' type='text/css'>
<link href='//fonts.googleapis.com/css?family=Open+Sans:400,300,300italic,400italic,600,600italic,700,700italic,800,800italic' rel='stylesheet' type='text/css'>
<link rel="stylesheet" type="text/css" href="css/style.css">
<link rel="stylesheet" href="css/flexslider.css" type="text/css" media="screen" />
<!---strat-slider---->
<script type="text/javascript" src="js/jquery-1.11.1.min.js"></script>
<!---//-slider---->
</head>
<body>

<%
		HttpSession adminSession =request.getSession();
		String login=(String)adminSession.getAttribute("username");
		if(login!=null && login!="")
		{}
		else{
			request.setAttribute("msg", "Login First");
			request.getRequestDispatcher("index.jsp").forward(request, response);
		}
		%>
	<div class="header_bg">
		<div class="container">
			<!-----start-header----->
			<div class="header">
				<!-- <div class="logo">
					<a href="index.html"><img src="images/election2024.jpeg" alt=" " /></a>
				</div> -->
				<nav class="navbar navbar-default">
					<!-- Brand and toggle get grouped for better mobile display -->
					<div class="navbar-header">
					  <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#bs-example-navbar-collapse-1">
						<span class="sr-only">Toggle navigation</span>
						<span class="icon-bar"></span>
						<span class="icon-bar"></span>
						<span class="icon-bar"></span>
					  </button>
					</div>

					<!-- Collect the nav links, forms, and other content for toggling -->
					<div class="collapse navbar-collapse nav-wil" id="bs-example-navbar-collapse-1">
						<ul class="nav navbar-nav">
							<li class="act"><a href="adminwelcome.jsp">Home</a></li>
							
							
							<li class="dropdown">
								<a class="dropdown-toggle" data-toggle="dropdown">Candidate<b class="caret"></b></a>
								<ul class="dropdown-menu multi-column columns-3">
									<div class="row">
										<div class="party">
											<ul class="multi-column-dropdown">
												<li><a href="candidate.jsp">Register Candidate</a></li>
												<li class="divider"></li>
												<li><a href="candidateRemove.jsp">Remove Candidate</a></li>
												
											</ul>
										</div>
									</div>
								</ul>
							</li>
							
							<li class="dropdown">
								<a class="dropdown-toggle" data-toggle="dropdown">Voter<b class="caret"></b></a>
								<ul class="dropdown-menu multi-column columns-3">
									<div class="row">
										<div class="party">
											<ul class="multi-column-dropdown">
												<li><a href="newVoter.jsp">Voter List</a></li>
												<li class="divider"></li>
												<li><a href="voterlist.jsp">Particular search Voter</a></li>
																</ul>
										</div>
									</div>
								</ul>
							</li>
							<li><a href="electionResult.jsp"> Result</a></li>
							<li><a href="graph.jsp">Graph</a></li>
							<li><a href="LogoutServlet">LogOut</a></li>
							
						</ul>
					</div><!-- /.navbar-collapse -->	
					
				</nav>
			</div>
		</div>
	</div>
	<div class="header_bottom">
	</div>
	
	<%
	
	String msg=(String)request.getAttribute("msg");
							if(msg!=null && msg!="")
							{
	%>
	<script type="text/javascript">
	alert('<%=msg%>');
	
	</script>
	<%
							}
	%>
<div class="banner">
		<div class="container">
	<div class="panel panel-primary" style="margin-top: 10%; width: 50%; margin-left: 25%;">
					 <div class="panel-heading"><center>Search Particular</center></div>
					 
					 <form method="get" action="voterlist.jsp">
					 <div class="panel-body">
					 
					 	<div class="input-group">
						    <span class="input-group-addon"><i class="glyphicon glyphicon-user"></i></span>
						    <input id="id" type="text" name="id"  class="form-control"  placeholder="id" pattern="[0-9]{1,1}"  placeholder="Id">
						  </div>
						  <div class="input-group">
						    <span class="input-group-addon"><i class="glyphicon glyphicon-lock"></i></span>
						    <input type="text" id="name" name="name" size="30" class="form-control"  pattern="[a-zA-Z]{3,30}"  placeholder="Name">
						  </div>
					 </div>
 					 <div class="panel-footer">
 					 <center>
 					 	<input type="submit" class="btn btn-success" value="Submit" style="width:25%;"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
 					 <input type="reset" class="btn btn-danger" value="Reset" style="width:25%;">
 					 </center>
 					 </div>
 					 </form>
 					 </div>
 					 <%
 					 if(request.getParameter("id")==null || request.getParameter("name")==null)
 					 {
 				
 					 }else
 					 {
 				int id1=0;
 					String id=request.getParameter("id");
 					if(id==null || id!="")
 					{
 					 id1= Integer.parseInt(id);
 					}
 					String name=request.getParameter("name");
 				    UserInterface u=new UserImpl();
 				    ArrayList<Register> al=u.getparticularvoter(id1,name);
 				    System.out.println("List size is:::: "+al.size());
 				    if(al.size()!=0)
 				    {
 					 %>
			<div class="panel panel-primary" style="margin-top: 10%; width: 80%; margin-left: 10%;">
					 <div class="panel-heading"><center>Voter Information</center></div>
					
					 <form method="post" action="CandidateServlet" enctype="multipart/form-data">
					 <div class="panel-body">
					   
					 	
					 	<table class="table table-stripped">
					 	<thead>
					 	<tr>
					    
					 	<th>First Name</th>
					 	<th>Last Name</th>
					 	<th>User Name</th>
					 	<th>Password</th>
					 	<th>Email</th>
					 	<th>Mobile</th>
					 	<th>Addhar Card</th>
					 	<th>Birthdate</th>
					 	
					 	</tr>
					 	</thead>
					 	<tbody>
					 	<%
					 	
					 	for(Register cb:al)
					 	{
					 		System.out.println("adhar::::::"+cb.getAddhar());
					 	%>
					 	
					 	<tr>
					 	
					 	<td><%=cb.getfName() %></td>
					 	<td><%=cb.getlName() %></td>
					 	<td><%=cb.getUsername() %></td>
					 <td><%=cb.getPassword() %></td>
					 <td><%=cb.getEmail() %></td>
					 	<td><%=cb.getMobile() %></td>
					 <td><%=cb.getAddhar() %></td>
					 	<td><%=cb.getBirthdate() %></td>
					 	
					 	
					 	
					 	</tr>
					 	
					 	<%} %>
					 	</tbody>
					 	</table>
					 	
						 
						  
						  
					 </div>
 					
			

  
 
</form> 

</div>
		
		</div>		
</div>
<%
 				    }
 				    else
 				    {
 				    	request.setAttribute("msg", "Incorrect ID and Name");
 				    }
 					 }
%>

  <!-- scroll_top_btn -->
		<script type="text/javascript" src="js/move-top.js"></script>
		<script type="text/javascript" src="js/easing.js"></script>
	    <script type="text/javascript">
			$(document).ready(function() {
			
				var defaults = {
		  			containerID: 'toTop', // fading element id
					containerHoverID: 'toTopHover', // fading element hover id
					scrollSpeed: 1200,
					easingType: 'linear' 
		 		};
				
				
				$().UItoTop({ easingType: 'easeOutQuart' });
				
			});
		</script>
		 <a href="#" id="toTop" style="display: block;"><span id="toTopHover" style="opacity: 1;"></span></a>
		<!--end scroll_top_btn -->
<!-- for bootstrap working -->
	 <script type="text/javascript" src="js/bootstrap-3.1.1.min.js"></script>
<!-- //for bootstrap working -->

</body>
</html>