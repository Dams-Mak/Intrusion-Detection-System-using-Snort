<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.dao.UserDao"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="com.spring.controller.LoginController"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">


<%
UserBean user = new UserBean();
if(request.getAttribute("msg") == null){
	String email = (String)session.getAttribute("email");

	if(email == null || email.equals(""))
	{
		response.sendRedirect("/IntrusionDetectionSystem/login");
	}
	session.setAttribute("email",email);

	UserDao userDao = new UserDao();
	session.setAttribute("userDetails",userDao.getUserDetails(email));
	user = (UserBean)session.getAttribute("userDetails");
	
}
else{
	session.setAttribute("email",request.getAttribute("msg"));

	String email = (String)session.getAttribute("email");

	if(email == null || email.equals("")){
		response.sendRedirect("/IntrusionDetectionSystem/login");
	}

	UserDao userDao = new UserDao();
	session.setAttribute("userDetails",userDao.getUserDetails(email));
	user = (UserBean)session.getAttribute("userDetails");
}
%>
<jsp:include page="header.jsp" />
<!--a href="logout">LOGOUT</a/-->
	<div class="content" style="color: black; float: left">
		<img alt="Intrusion Detection" src="images/q1.jpg"
				style="border: 5px solid black; height: 120px; width: 200px; margin-top: 15px; margin-left: 500px; border-radius: 10px">

		<p>An intrusion detection system (IDS) is a device or software
			application that monitors a network or systems for malicious activity
			or policy violations. Any detected activity or violation is typically
			reported either to an administrator or collected centrally using a
			security information and event management (SIEM) system. A SIEM
			system combines outputs from multiple sources, and uses alarm
			filtering techniques to distinguish malicious activity from false
			alarms.
		<p>
			<br>
		<p>There is a wide spectrum of IDS, varying from antivirus
			software to hierarchical systems that monitor the traffic of an
			entire backbone network.[citation needed] The most common
			classifications are network intrusion detection systems (NIDS) and
			host-based intrusion detection systems (HIDS). A system that monitors
			important operating system files is an example of a HIDS, while a
			system that analyzes incoming network traffic is an example of a
			NIDS. It is also possible to classify IDS by detection approach: the
			most well-known variants are signature-based detection (recognizing
			bad patterns, such as malware) and anomaly-based detection (detecting
			deviations from a model of "good" traffic, which often relies on
			machine learning). Some IDS have the ability to respond to detected
			intrusions. Systems with response capabilities are typically referred
			to as an intrusion prevention system.</p>


  </div>


</body>
<%
LoginController loginController = new LoginController();
loginController.logAttack();
%>
</html>