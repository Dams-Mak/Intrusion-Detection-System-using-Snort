<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.bean.UserBean"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"></jsp:include>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Profile</h1>
	</section>
	<section class="content">
	<div style="padding-left: 30%; padding-right: 30%;">
		<section class="content with-border" style="">
		<div class="row">
			<!-- left column -->
			<div class="col-md-12">
				<!-- general form elements -->
				<div class="box box-primary">
					
					<form role="form" action="addRuleMessage" method="POST">

						<div class="box-body">
							<br>

							<div class="form-group">
								<label for="exampleInputEmail1">Enter Rule</label> <input
									type="text" class="form-control" required placeholder=""
									name="rule" required>
							</div>
							
							<div class="box-footer">
								<button type="submit" class="btn btn-primary">Add Rule</button>
							</div>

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