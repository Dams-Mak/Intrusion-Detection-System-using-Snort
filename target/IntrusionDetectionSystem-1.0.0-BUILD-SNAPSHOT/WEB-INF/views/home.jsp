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
$( document ).ready(function() {
    $("homeId").addClass("active");
});
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Home</h1>
	</section>
	
	<section class="content">
	 <img alt="Intrusion Detection" src="images/h2.jpg" style="border: 5px solid green; height: 150px; width: 250px; margin-top: 2px; margin-left: 200px; border-radius: 10px">
	<img alt="Intrusion Detection" src="images/h1.jpg" style="border: 5px solid green; height: 150px; width: 250px; margin-top: 2px; margin-left: 250px; border-radius: 10px">
	
	
	<br><div><h3>What We are....</h3></div>
	<P><h4>
	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Many organizations need an efficient security tool for
preserving their data and network security. Especially,
organizations of financial, product trading and data service via
internet system need the highest security for customers data. If
those data are stolen by the people who have a malicious
intention, it will cause high damage to the business. Moreover,
the network communication technology is fast improved and
more complicated noun. If the organization does not have an
efficient security tools for protecting data and network security which will be the method for the attacker damaged the
network.<br><br>
Detecting and monitoring the data packet traffic on the network.
When it founds the abnormal data of packet traffic which is the
attacking pattern, the system will generate alert. Then the IDS
are becoming the important tool for secure the data and
network system. Moreover, this is the one of the most
interesting security research topics of the researcher around the
world. There are two detection techniques: Anomaly Intrusion
Detection and Misuse Intrusion Detection. The intrusion
detection systems are also divided into two types: Host-base
Intrusion Detection System (HDIS) and Network-base
Intrusion Detection System (NIDS) [1-2] such as Snort.
<br><br>
Snort is a popular Intrusion Detection and Protection
System (IDS/IPS) which use for protecting the systems risk
from attacker. It is an open source lightweight software, was
developed by Martin Roesch with C language in 1998 [3].
Snort can be installed on almost computer architecture and
operating system platform. Moreover, Snort-IDS also generate
alert in the real-time [4-5]. It searches and matches the network
traffics data packet with the rules for checking abnormal data
packet traffic. The rules of Snort-IDS are in the form of single
line. It is easy to read and understand, and also can be
modified. Snort-IDSs basic components consist of: Packet
Decoder, Preprocessor, Detection Engine, Logging and
Alerting System, and Output Modules
<br><br>
The Snort-IDS utilize the rules matching with the data
packet traffic network. Figure 1 shows the basic structure of the
Snort-IDS rules which are divided into two logical parts: the
rule header and the rule option. Figure 2 shows each field in the
rule header of the Snort-IDS rules. It contains the criteria
definition for matching between a rule and the data packet
traffic network. In addition, the action field of the rule header
also able to define the type of action such as pass, log alert etc.
The rule options follow the rule header and they are within a
pair of parentheses. In general, each option of the rule option consists of two parts: a keyword and an argument. The
keyword options extract from arguments with emblem colon.
Argument of the keyword is option inside the emblem double
quotes and each rule is separated by the emblem semicolon.
	</h4></P>
	
</div>
<%@ include file="footer.html"%>