<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib prefix="s" uri="http://www.springframework.org/tags/form"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="com.spring.dao.UserDao"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"></jsp:include>
<%
	UserBean user = new UserBean();
	user = (UserBean) session.getAttribute("userDetails");
%>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Change Profile</h1>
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
					<form action="uploadFile" enctype="multipart/form-data" method="POST">
					<input type="hidden" name="id" value="<%=user.getId()%>"/>
						<div class="box-body">
						
							<div class="form-group">
								<label for="exampleInputEmail1">Photo</label> <input type="file" name="file">
							</div>
					 	<div class="form-group">
								<label for="exampleInputEmail1">Email</label> <input
									type="text" class="form-control" id="exampleInputEmail1"
									value="<%=user.getEmail() %>" name="email">
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">First Name</label> <input
									type="text" class="form-control" id="exampleInputEmail1"
									value="<%=user.getfName() %>" name="fName">
							</div>
							 <div class="form-group">
								<label for="exampleInputEmail1">Last Name</label> <input
									type="text" class="form-control" id="exampleInputEmail1"
									value="<%=user.getlName() %>" name="lName">
							</div>
						</div>
						<!-- /.box-body -->

						<div class="box-footer">
							<button type="submit" class="btn btn-primary">Save
								Changes</button>
							<a href="profile">Cancel</a>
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