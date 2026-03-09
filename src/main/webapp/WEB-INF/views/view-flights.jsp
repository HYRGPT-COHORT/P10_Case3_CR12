<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

<head>

<title>View Flights</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css"
	rel="stylesheet">

<style>
body {
	background: #f5f7fb;
}

.flight-badge {
	background: #0d6efd;
	color: white;
	padding: 4px 10px;
	border-radius: 6px;
	font-size: 13px;
}

.revenue {
	color: #198754;
	font-weight: 600;
}

.tabs button {
	margin-right: 10px;
}
</style>

</head>

<body>

	

	<nav class="navbar navbar-dark bg-dark navbar-expand-lg">

		<div class="container">

			<a class="navbar-brand fw-bold"
				href="${pageContext.request.contextPath}/"> <i
				class="bi bi-airplane-engines"></i> Flight Reservation System

			</a>

			<div class="ms-auto text-white">

				<i class="bi bi-person-circle"></i>

				<c:set var="email" value="${sessionScope.loggedUser.email}" />

				${email.substring(0,email.indexOf('@'))} <a
					href="${pageContext.request.contextPath}/logout"
					class="btn btn-sm btn-outline-light ms-3"> Logout </a>

			</div>

		</div>

	</nav>


	

	<div class="container mt-3">

		<nav>

			<ol class="breadcrumb">

				<li class="breadcrumb-item"><a
					href="${pageContext.request.contextPath}/"> Home </a></li>

				<li class="breadcrumb-item"><a
					href="${pageContext.request.contextPath}/admin/dashboard">
						Admin Dashboard </a></li>

				<li class="breadcrumb-item active">View Flights</li>

			</ol>

		</nav>

	</div>



	

	<div class="container mt-4">

		<div class="d-flex justify-content-between align-items-center mb-2">

			<h3>

				<i class="bi bi-airplane"></i> Flight Journey Status

			</h3>

			<a href="${pageContext.request.contextPath}/admin/dashboard"
				class="btn btn-secondary btn-sm"> Back to Dashboard </a>

		</div>

		<p class="text-muted">

			Current Date :
			<%=new java.text.SimpleDateFormat("dd MMM yyyy").format(new java.util.Date())%>

		</p>



		

		<div class="tabs mb-3">

			<button id="upcomingBtn" class="btn btn-primary btn-sm"
				onclick="showTab('upcoming')">Upcoming Journeys</button>

			<button id="completedBtn" class="btn btn-outline-primary btn-sm"
				onclick="showTab('completed')">Completed Journeys</button>

		</div>



		

		<div id="upcomingTab">

			<div class="card shadow p-4">

				<div class="table-responsive">

					<table id="upcomingTable" class="table table-striped table-hover">

						<thead class="table-dark">

							<tr>

								<th>Flight</th>
								<th>Journey Date</th>
								<th>Passengers</th>
								<th>Bookings</th>
								<th>Total Revenue</th>
								<th>Days Until Journey</th>

							</tr>

						</thead>

						<tbody>

							<c:forEach items="${upcomingFlights}" var="f">

								<tr>

									<td><span class="flight-badge"> ${f.flightNumber} </span>

									</td>

									<td>${f.journeyDate}</td>

									<td>${f.totalPassengers}</td>

									<td>${f.totalBookings}</td>

									<td class="revenue">₹${f.totalRevenue}</td>

									<td>${f.daysUntilJourney}days</td>

								</tr>

							</c:forEach>

						</tbody>

					</table>

				</div>

			</div>

		</div>



		

		<div id="completedTab" style="display: none">

			<div class="card shadow p-4">

				<div class="table-responsive">

					<table id="completedTable" class="table table-striped table-hover">

						<thead class="table-dark">

							<tr>

								<th>Flight</th>
								<th>Journey Date</th>
								<th>Passengers</th>
								<th>Bookings</th>
								<th>Total Revenue</th>
								<th>Days Completed</th>

							</tr>

						</thead>

						<tbody>

							<c:forEach items="${completedFlights}" var="f">

								<tr>

									<td><span class="flight-badge"> ${f.flightNumber} </span>

									</td>

									<td>${f.journeyDate}</td>

									<td>${f.totalPassengers}</td>

									<td>${f.totalBookings}</td>

									<td class="revenue">₹${f.totalRevenue}</td>

									<td>${f.daysCompleted}days ago</td>

								</tr>

							</c:forEach>

						</tbody>

					</table>

				</div>

			</div>

		</div>

	</div>



	

	<footer class="text-center mt-5 text-muted">

		<hr>

		<p>© 2026 Flight Reservation. All rights reserved.</p>

	</footer>



	

	<script>

function showTab(tab){

const upcomingTab = document.getElementById("upcomingTab");
const completedTab = document.getElementById("completedTab");

const upcomingBtn = document.getElementById("upcomingBtn");
const completedBtn = document.getElementById("completedBtn");

upcomingTab.style.display = "none";
completedTab.style.display = "none";

upcomingBtn.classList.remove("btn-primary");
upcomingBtn.classList.add("btn-outline-primary");

completedBtn.classList.remove("btn-primary");
completedBtn.classList.add("btn-outline-primary");

if(tab==="upcoming"){
upcomingTab.style.display="block";
upcomingBtn.classList.remove("btn-outline-primary");
upcomingBtn.classList.add("btn-primary");
}

if(tab==="completed"){
completedTab.style.display="block";
completedBtn.classList.remove("btn-outline-primary");
completedBtn.classList.add("btn-primary");
}

}

</script>



	

	<script>

function addPagination(tableId, rowsPerPage){

const table = document.getElementById(tableId);

const rows = table.querySelectorAll("tbody tr");

const pagination = document.createElement("div");

pagination.classList.add("mt-3");

table.after(pagination);

let currentPage = 1;

function showPage(page){

currentPage = page;

let start = (page-1) * rowsPerPage;

let end = start + rowsPerPage;

rows.forEach((row,i)=>{

row.style.display = (i>=start && i<end) ? "" : "none";

});

renderPagination();

}

function renderPagination(){

pagination.innerHTML="";

let pageCount = Math.ceil(rows.length / rowsPerPage);

for(let i=1;i<=pageCount;i++){

let btn = document.createElement("button");

btn.innerText = i;

btn.className = "btn btn-sm btn-primary me-1";

btn.onclick = ()=> showPage(i);

pagination.appendChild(btn);

}

}

showPage(1);

}

addPagination("upcomingTable",5);
addPagination("completedTable",5);

</script>


</body>

</html>