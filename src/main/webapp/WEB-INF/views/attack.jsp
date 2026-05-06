<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.dao.UserDao"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="com.spring.controller.LoginController"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"/>
<script>
	$(document).ready(function() {
		$("attackId").addClass("active");
	});
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Live Attack</h1>
	</section>
	<section class="content"> 


	<video width="400" height="1000" controls style=" height: 320px; width: 600px; margin-top: 15px; margin-left: 250px;">
  <source src="images/testing.mp4" type="video/mp4">
Your browser does not support the video tag.
</video>
	<p>Under Construction</p>
	</section>
</div>
<%@ include file="footer.html"%>