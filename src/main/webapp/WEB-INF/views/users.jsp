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
		$("homeId").removeClass("Daminee");
		$("threatId").addClass("Daminee");
	});
</script>

<script type="text/javascript" charset="utf8"
	src="http://ajax.aspnetcdn.com/ajax/jquery.dataTables/1.9.4/jquery.dataTables.min.js"></script>
<script>
  $(function () {
    $('#example2').DataTable({
      "paging": true,
      "lengthChange": false,
      "searching": false,
      "ordering": true,
      "info": true,
      "autoWidth": false
    });
  });
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Users</h1>
	</section>
	<section class="content">
	<div class="row">
		<div class="col-xs-12">
			<div class="box" style="overflow:auto">
				<div class="box-header">
					<h3 class="box-title">Current Users</h3>
				</div>
				<!-- /.box-header -->
				<div class="box-body">
					<div id="example2_wrapper"
						class="dataTables_wrapper form-inline dt-bootstrap">
						<div class="row">
							<div class="col-sm-6"></div>
							<div class="col-sm-6"></div>
						</div>
						<div class="row">
							<div class="col-sm-12">
								<table id="example2"
									class="table table-bordered table-hover dataTable  table-striped" role="grid"
									aria-describedby="example2_info">
									<thead>
										<tr role="row">
											<th class="sorting_asc" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1" aria-sort="ascending"
												aria-label="Rendering engine: activate to sort column descending">Id</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Browser: activate to sort column ascending">Name</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Platform(s): activate to sort column ascending">Last Name</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Engine version: activate to sort column ascending">View Details</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Delete</th>											
										</tr>
									</thead>
									<tbody>

										<%
											UserDao userDao = new UserDao();
											List<UserBean> userBeanlist = userDao.getAllUserDetails();
											for (UserBean userBean : userBeanlist) {
										%>
										<tr role="row" class="odd">
											<td class="sorting_1"><%=userBean.getId()%></td>
											<td><%=userBean.getfName() %></td>
											<td><%=userBean.getlName()%></td>
											<td>
											<form action="viewUserDetails?userid=<%=userBean.getId()%>" method="POST">
											<button type="submit" class="btn btn-primary bg-green">View User Details</button>
											</form>
											</td>
											<td>
											<form action="deleteUser?userid=<%=userBean.getId()%>" method="POST">
											<button type="submit" class="btn btn-primary bg-red" <%if(userBean.getEmail().equals("intrusiondetectionco@gmail.com")){%> Disabled <%} %> >Delete User</button>
											</form> 
											</td>
										</tr>

										<%
											}
										%>
									</tbody>
								</table>
							</div>
	</section>
</div>
<%@ include file="footer.html"%>