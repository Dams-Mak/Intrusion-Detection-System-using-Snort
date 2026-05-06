<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.dao.UserDao"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="com.spring.controller.LoginController"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
  
<jsp:include page="header.jsp"></jsp:include>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.7.2/jquery.min.js"></script>
 
<script type="text/javascript">
 
 
var url = 'file'
 
$(document).ready(function() {
 
$.ajaxSetup({ cache: false }); 
 
setInterval(function() {$("#tab1").load('file'); },10000);

});
 
</script>
<script>
	$(document).ready(function() {
		$("homeId").removeClass("active");
		$("threatId").addClass("active");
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
	<h1>Threat</h1>
	</section>
	<section class="content">
	<div class="row">
		<div class="col-xs-12">
			<div class="box" style="overflow:auto">
				<div class="box-header">
					<h3 class="box-title">current attacks</h3>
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
									aria-describedby="example2_info" style="overflow:auto">
									<thead>
										<tr role="row">
											<th class="sorting_asc" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1" aria-sort="ascending"
												aria-label="Rendering engine: activate to sort column descending">Generator
												ID</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Browser: activate to sort column ascending">Message</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Platform(s): activate to sort column ascending">Priority</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="Engine version: activate to sort column ascending">Date</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Source
												Ip Address</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Source
												Port</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Destination
												Ip Address</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Destination
												Port</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Protocol</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Time
												To Live</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">TOS</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">IdNo</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Packet
												Length</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">DGM
												Length</th>
											<th class="sorting" tabindex="0" aria-controls="example2"
												rowspan="1" colspan="1"
												aria-label="CSS grade: activate to sort column ascending">Length</th>
										</tr>
									</thead>
									<tbody>
										
										<%
										//response.setIntHeader("Refresh", 5);
											//LoginController loginController = new LoginController();
											//loginController.logAttack();
										    LogDao logDao = new LogDao();
											List<LogBean> logBeanList = logDao.getAllDetails();
											for (LogBean logBean : logBeanList) {
										%>
										
										<tr role="row" class="odd" id="tab1">
											<td class="sorting_1"><%=logBean.getGid()%></td>
											<td><%=logBean.getMsg()%></td>
											<td><%=logBean.getPriority()%></td>
											<td><%=logBean.getDateTime()%></td>
											<td><%=logBean.getSc_ip()%></td>
											<td><%=logBean.getSc_port()%></td>
											<td><%=logBean.getDs_ip()%></td>
											<td><%=logBean.getDs_port()%></td>
											<td><%=logBean.getProtocol()%></td>
											<td><%=logBean.getTtl()%></td>
											<td><%=logBean.getTos()%></td>
											<td><%=logBean.getIdno()%></td>
											<td><%=logBean.getIpLen()%></td>
											<td><%=logBean.getDgmLen()%></td>
											<td><%=logBean.getLen()%></td>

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