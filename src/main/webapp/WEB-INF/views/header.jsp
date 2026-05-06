<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.dao.UserDao"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="java.io.File"%>

<%@ page import="com.spring.controller.LoginController"%>
<!DOCTYPE html>
<html>
<head>
<%
	UserBean user = new UserBean();
	if (request.getAttribute("msg") == null) {
		String email = (String) session.getAttribute("email");

		if (email == null || email.equals("")) {
			response.sendRedirect("/IntrusionDetectionSystem/login");
		}
		session.setAttribute("email", email);

		UserDao userDao = new UserDao();
		session.setAttribute("userDetails", userDao.getUserDetails(email));
		user = (UserBean) session.getAttribute("userDetails");

	} else {
		session.setAttribute("email", request.getAttribute("msg"));

		String email = (String) session.getAttribute("email");

		if (email == null || email.equals("")) {
			response.sendRedirect("/IntrusionDetectionSystem/login");
		}

		UserDao userDao = new UserDao();
		session.setAttribute("userDetails", userDao.getUserDetails(email));
		user = (UserBean) session.getAttribute("userDetails");
	}
%>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<title>Intrusion Detection</title>
<!-- Tell the browser to be responsive to screen width -->
<meta
	content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"
	name="viewport">


<script src="js/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="js/bootstrap.min.js"></script>
<!-- FastClick -->
<script src="js/fastclick.js"></script>
<!-- AdminLTE App -->
<script src="js/app.min.js"></script>
<!-- AdminLTE for demo purposes -->
<script src="js/demo.js"></script>

<link rel="stylesheet" href="css/bootstrap.min.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
<link rel="stylesheet" href="css/AdminLTE.min.css">
<link rel="stylesheet" href="css/skins.min.css">

<link rel="stylesheet/less" type="text/css" href="js/sidebar.less" />
<link rel="stylesheet/less" type="text/css" href="js/sidebar-mini.less" />
<link rel="stylesheet/less" type="text/css"
	href="js/control-sidebar.less" />
</head>
<body class="hold-transition skin-blue sidebar-mini">
	<div class="wrapper">

		<header class="main-header">
			<!-- Logo -->
			<a href="#" class="logo"> <span class="logo-mini"><b>I</b>DS</span>
				<!-- logo for regular state and mobile devices --> <span
				class="logo-lg"><b>Intrusion</b>Detection</span>
			</a>
			<!-- Header Navbar: style can be found in header.less -->
			<nav class="navbar navbar-static-top">
				<!-- Sidebar toggle button-->
				<a href="#" class="sidebar-toggle" data-toggle="offcanvas"
					role="button"> <span class="sr-only">Toggle navigation</span> <span
					class="icon-bar"></span> <span class="icon-bar"></span> <span
					class="icon-bar"></span>
				</a>

				<div class="navbar-custom-menu">
					<ul class="nav navbar-nav">
						<!-- Messages: style can be found in dropdown.less-->
						<!-- User Account: style can be found in dropdown.less -->
						<li class="dropdown user user-menu"><a href="#"
							class="dropdown-toggle" data-toggle="dropdown"> <img
								src="images/m3.png" class="user-image" alt="User Image">

						</a>
							<ul class="dropdown-menu">
								<!-- User image -->
								<li class="user-header"><img src="images/m3.png"
									class="img-circle" alt="User Image">

									<p>
										<%=user.getfName()%>
										<small><%=user.getEmail()%></small>
									</p></li>
								<!-- Menu Footer-->
								<li class="user-footer">
									<div class="pull-left">
										<a href="changePassword" class="btn btn-default btn-flat">Change
											Password</a>
									</div>
									<div class="pull-right">
										<a href="logout" class="btn btn-default btn-flat">Sign out</a>
									</div>
								</li>
							</ul></li>
						<!-- Control Sidebar Toggle Button -->
					</ul>
				</div>
			</nav>
		</header>

		<!-- Left side column. contains the logo and sidebar -->
		<aside class="main-sidebar">
			<!-- sidebar: style can be found in sidebar.less -->
			<section class="sidebar">
				<!-- Sidebar user panel -->
				<div class="user-panel">
					<div class="pull-left image">
						<img src="images/m3.png" class="user-image" alt="User Image">
					</div>
					<div class="pull-left info">
						<p><%=user.getfName()%></p>
						<a href="#"><i class="fa fa-circle text-success"></i> Online</a>
					</div>
				</div>
				<form action="#" method="get" class="sidebar-form">
					<div class="input-group">
						<input type="text" name="q" class="form-control"
							placeholder="Search..."> <span class="input-group-btn">
							<button type="submit" name="search" id="search-btn"
								class="btn btn-flat">
								<i class="fa fa-search"></i>


							</button>
						</span>
					</div>
				</form>
				<ul class="sidebar-menu">
					<li class="header">MAIN NAVIGATION</li>
					<li class="active treeview" id="homeId"><a href="home"><i
							class="fa fa-home"></i><span>Home</span></a></li>
					<li class="treeview" id="profileId"><a href="profile"><i
							class="fa fa-user"></i><span>Profile</span></a></li>
					<li class="treeview" id="threatId"><a href="threat"><i
							class="fa fa-user-secret"></i><span> Threat</span></a></li>
					<li class="treeview" id="attackId"><a href="attack"><i
							class="fa fa-eye"></i><span> Live Attack</span></a></li>
					<li class="treeview" id="analysisId"><a href="userDetails"><i
							class="fa fa-edit"></i><span> Analysis</span></a></li>
					<%
						if (user.getEmail().equals("intrusiondetectionco@gmail.com")) {
					%>
					
						<li class="treeview" id="analysisId"><a href="users"><i
							class="fa fa-edit"></i><span>Users</span></a></li>
					<li class="treeview"><a href="#"> <i class="fa fa-files-o"></i>
							<span>Add</span> <span class="pull-right-container"> <span
								class="label label-primary pull-right">2</span>
						</span>
					</a>
						<ul class="treeview-menu">
							<li><a href="addRule"><i class="fa fa-circle-o"></i> Add
									Rule</a></li>
							<li><a href="attack_register"><i class="fa fa-circle-o"></i>
									Add Attack</a></li>
						</ul></li>

					<%
						}
					%>
					<li class="treeview" id="aboutUsId"><a href="about"><i
							class="fa fa-users"></i> <span>About Us</span></a></li>
					<li class="treeview" id="contactUsId"><a href="contact"><i
							class="fa fa-envelope"></i> <span>Contact Us</span></a></li>


				</ul>
			</section>
		</aside>