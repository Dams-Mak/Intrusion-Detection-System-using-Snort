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
	<h1>Change Password</h1>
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
					<form role="form" action="changePasswordController">
						<input type="hidden" name="userName" value="<%=user.getEmail()%>">
						<div class="box-body">
							<div class="form-group">
								<label for="exampleInputEmail1">Current Password</label> <input
									type="password" class="form-control" id="exampleInputEmail1"
									placeholder="Enter Current Password" name="password">
							</div>
							<div class="form-group">
								<label for="exampleInputPassword1">New Password</label> <input
									type="password" class="form-control" id="exampleInputPassword1"
									placeholder="New Password" name="newPassword">
							</div>
							<div class="form-group">
								<label for="exampleInputFile">Confirm New Password</label> <input
									type="password" class="form-control" id="exampleInputPassword1"
									placeholder="Confirm Password" name="confirmPassword">
							</div>

						</div>
						<!-- /.box-body -->

						<div class="box-footer">
							<button type="submit" class="btn btn-primary">Confirm
								Changes</button>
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