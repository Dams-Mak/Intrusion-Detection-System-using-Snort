<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" import="com.spring.dao.LogDao"%>
<%@taglib prefix="js" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List"%>
<%@ page import="com.spring.bean.LogBean"%>
<%@ page import="com.spring.bean.attackBean"%>
<%@ page import="com.spring.dao.UserDao"%>
<%@ page import="com.spring.bean.UserBean"%>
<%@ page import="com.spring.controller.LoginController"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<jsp:include page="header.jsp"></jsp:include>
<script>
	$(document).ready(function() {
		$("homeId").removeClass("active");
		$("threatId").addClass("active");
	});
</script>

<script type="text/javascript" charset="utf8"
	src="http://ajax.aspnetcdn.com/ajax/jquery.dataTables/1.9.4/jquery.dataTables.min.js"></script>
	<script src="js/Chart.min.js"></script>
	<%
	LogDao logdao = new LogDao();
	List<attackBean> attacks = logdao.getAllAttackDetails("");%>
	<input type="hidden" name="totalCount" value="<%= attacks.size() %>">
	%>
<script>
	$(function() {
		var pieChartCanvas = $("#pieChart").get(0).getContext("2d");
		var pieChart = new Chart(pieChartCanvas);
		var PieData=[];
		var color = ["#73c6b6","#bb8fce","#2e4053","#a93226","#884ea0","#d7dbdd"];
		
		for(var i=0; i<<%=attacks.size()%>; i++){
			//PieData[data[i].id] = data[i].name;
			var jsonObj = {
					value : parseInt($("#count"+(i+1)).val()),
					label : $("#name"+(i+1)).val(),
					highlight : color[i],
					color : color[i]
		};
			PieData.push(jsonObj);
			
		}
		
		var pieOptions = {
			//Boolean - Whether we should show a stroke on each segment
			segmentShowStroke : true,
			//String - The colour of each segment stroke
			segmentStrokeColor : "#fff",
			//Number - The width of each segment stroke
			segmentStrokeWidth : 2,
			//Number - The percentage of the chart that we cut out of the middle
			percentageInnerCutout : 50, // This is 0 for Pie charts
			//Number - Amount of animation steps
			animationSteps : 100,
			//String - Animation easing effect
			animationEasing : "easeOutBounce",
			//Boolean - Whether we animate the rotation of the Doughnut
			animateRotate : true,
			//Boolean - Whether we animate scaling the Doughnut from the centre
			animateScale : false,
			//Boolean - whether to make the chart responsive to window resizing
			responsive : true,
			// Boolean - whether to maintain the starting aspect ratio or not when responsive, if set to false, will take up entire container
			maintainAspectRatio : true,
		//String - A legend template
		};
		pieChart.Doughnut(PieData, pieOptions);

	});
</script>
<div class="content-wrapper">
	<section class="content-header">
	<h1>Users</h1>
	</section>
	<%
	int i=0;
	for(attackBean ab:attacks){
		i++;
	%>
	
	<input type="hidden" id="name<%= i%>" value="<%= ab.getAname()%>">
	<input type="hidden" id="count<%= i%>" value="<%= ab.getCount()%>">
	<%} %>  
	<section class="content">
	<div class="row">
		<div class="col-md-6">

			<!-- /.box -->

			<!-- DONUT CHART -->
			<div class="box box-danger">
				<div class="box-header with-border">
					<h3 class="box-title">Attack Details</h3>

					<div class="box-tools pull-right">
						<button type="button" class="btn btn-box-tool"
							data-widget="collapse">
							<i class="fa fa-minus"></i>
						</button>
						<button type="button" class="btn btn-box-tool"
							data-widget="remove">
							<i class="fa fa-times"></i>
						</button>
					</div>
				</div>
				<div class="box-body">
					<canvas id="pieChart" style="height:1000px"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>
</section>
</div>
<%@ include file="footer.html"%>