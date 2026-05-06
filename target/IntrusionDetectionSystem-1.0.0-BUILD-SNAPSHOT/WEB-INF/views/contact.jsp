<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"></jsp:include>
<script>
$("#main").ready(function() {
    $("contactUsId").addClass("active");
});
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Contact Us</h1><br>
	<h2><b>Get in touch</b></h2>
	<p>
	<h4>For ongoing information about our activity this site <b>Intrusion Detection System</b>. 
	Also, feel free to contact us with service questions, media requests, 
	bug reports and any other inquiry that you may have. This is also the 
	place to ask for further information about premium services and privileged
	 access to VirusTotal resources.</h4></p>
	 <p><h4>The following form is equivalent to writing an e-mail to <b>intrusiondetectionco@gmail.com</b>, some subject suggestions have been embedded in the corresponding drop down list, do not hesitate to contact us regarding any other subject that may consider relevant.</h4></p>
	</section>
	<section class="content">

	<div style="padding-left: 30%; padding-right: 30%;">
		<section class="content with-border" style="">
		<div class="row">
			<!-- left column -->
			<div class="col-md-12">
				<!-- general form elements -->
				<div class="box box-primary">
					<!-- form start -->
					<form role="form" action="sendFeedback" method="post">
						<div class="box-body"><br>
							
							<div class="form-group">
								<label for="exampleInputEmail1">Name</label> 
								<input type="text" class="form-control" pattern="^[A-Za-z]{3,}$" required
									placeholder="Eg: xyz" name="ename">
							</div>
							<div class="form-group">
								<label for="exampleInputPassword1">contact</label> 
									<input type="text" class="form-control" pattern="^[0-9]{10}$" required
									placeholder="Eg :1234567893" name="econtact">
							</div>
							<div class="form-group">
								
								<label for="exampleInputFile">Email</label> <input
									type="text" class="form-control" placeholder="Eg : abc@gmail.com" name="email" pattern="^[a-zA-Z0-9.!#$%&*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$" required">
							</div>
							<div class="form-group">
							<label for="exampleInputPassword1">Message</label> 
								<select class="form-control">
                   					 <option>Select</option>
                    				 <option>Suggestions and ideas</option>
                   					 <option>Bug report</option>
                    				 <option>Other</option>
                   				 </select>
								</div>
							<div class="form-group">
								<label for="exampleInputFile">Comments</label>
								<textarea class="form-control" id="exampleInputPassword1" name="comment" placeholder="Eg : nice site"></textarea> 
									
							</div>

						</div>
						<!-- /.box-body -->

						<div class="box-footer">
							<button type="submit" class="btn btn-primary">Send Message
								</button>
						</div>
					</form>
				</div>
			</div>
		</div>
		</section>
	</div>
	</section>
</div>
<%@ include file="footer.html"%>