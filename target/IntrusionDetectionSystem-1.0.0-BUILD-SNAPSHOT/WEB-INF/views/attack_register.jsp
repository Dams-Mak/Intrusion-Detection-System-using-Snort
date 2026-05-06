<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.bean.UserBean"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"/>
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
					<%
						LogDao log = new LogDao();
						List<String> msgs = log.getDistinctAttackMsg();
					%>
					<form role="form" action="addAttackMsg" method="POST">

						<div class="box-body">
							<br>

							<div class="form-group">
								<label for="exampleInputEmail1">Enter Attack Name</label> <input
									type="text" class="form-control" required placeholder="Eg: xyz"
									name="msg" required>
							</div>
							<div class="form-group">
								<label for="exampleInputEmail1">Select Attack Message</label> <select
									name="attackName" multiple="multiple" class="form-control" required>
									<%
										for (String message : msgs) {
									%>
									<option value="<%=message%>"><%=message%></option>
									<%
										}
									%>
								</select>
							</div>
							<div class="box-footer">
								<button type="submit" class="btn btn-primary">Add
									Attack Message</button>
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