<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"></jsp:include>
<script>
$( document ).ready(function() {
    $("aboutUsId").addClass("active");
});
</script>
<script>
	$(document).ready(function() {
		$("analysisId").addClass("active");
	});
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>About</h1>
	</section>
	<section class="content"> <img alt="Intrusion Detection"
		src="images/Daminee.png"
		style="border: 5px solid green; height: 150px; width: 250px; margin-top: 2px; margin-left: 500px; border-radius: 10px">
<br>
<h2><b>IDS ?</b></h2>
<p><b>Intrusion Detection Systems</b> help information systems prepare for, and deal with attacks. They accomplish this by collecting information from a variety of systems and network sources, and then analyzing the information for possible security problems. An intrusion detection system (IDS) examines system or network activity to find possible intrusions or attacks. Intrusion detection systems are either network-based or host-based. Network based intrusion detection systems are most common, and examine passing network traffic for signs of intrusion. Host-based systems look at user and process activity on the local machine for signs of intrusion. Since each type has specific strengths and weaknesses.</p>
<p>An Intrusion detection System<b> (IDS) </b> is a mechanism to detect abnormal or suspicious activity on given target to address the problems as quickly as possible. Intrusion Detection is the act of detecting unwanted traffic on a network on a device. A intrusion Detection System (IDS) provides a layer of defense which monitors network traffic for predefined suspicious activity or pattern, and alert system administrators when potential hostile traffic is detected. An Intrusion detection system must reliably detect malicious activities in network and must perform efficiently to cope with large amount of network traffic. An IDS can be a piece of installed software or a physical appliance. Many IDS tools will also store a detected event in along to be reviewed at a later date or will combine events with other data to make decisions regarding policies or damage control. Various types of attacks that can be detected in a simulated network environment.</p>

<h2><b>Different types of attacks</b></h2>
<p>1) Denial of Service (Dos attacks)</p>
<p>2) Probe attacks</p>
<p>3) R2L (Remote to Local)</p>
<p>4) U2R (User to Root)</p>
	</section>
</div>


<%@ include file="footer.html"%>