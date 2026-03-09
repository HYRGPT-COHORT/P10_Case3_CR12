<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

<head>

<title>My Bookings</title>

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

.status-confirmed {
	background: #198754;
	color: white;
	padding: 4px 10px;
	border-radius: 6px;
	font-size: 13px;
}

.status-cancelled {
	background: #dc3545;
	color: white;
	padding: 4px 10px;
	border-radius: 6px;
	font-size: 13px;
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
					href="${pageContext.request.contextPath}/user-dashboard"> User
						Dashboard </a></li>

				<li class="breadcrumb-item active">View My Bookings</li>

			</ol>

		</nav>

	</div>



	<div class="container mt-4">

		<h3 class="mb-4">

			<i class="bi bi-ticket-perforated"></i> My Bookings

		</h3>


		<div class="card shadow p-4">

			<div class="table-responsive">

				<table id="bookingTable" class="table table-striped table-hover">

					<thead class="table-dark">

						<tr>

							<th>Booking ID</th>

							<th>Flight Number</th>

							<th>Journey Date</th>

							<th>Seats</th>

							<th>Status</th>

							<th>View Ticket</th>

							<th>Cancel</th>

						</tr>

					</thead>


					<tbody>

						<c:forEach items="${bookings}" var="b">

							<tr>

								<td>${b.bookingId}</td>

								<td>${b.flightNumber}</td>

								<td>${b.journeyDate}</td>

								<td>${b.seats}</td>

								<td><c:choose>

										<c:when test="${b.status=='CONFIRMED'}">

											<span class="status-confirmed"> Confirmed </span>

										</c:when>

										<c:otherwise>

											<span class="status-cancelled"> Cancelled </span>

										</c:otherwise>

									</c:choose></td>

								<td><a
									href="${pageContext.request.contextPath}/view-ticket/${b.bookingId}"
									class="btn btn-info btn-sm"> View Ticket </a></td>

								<td><c:choose>

										<c:when test="${b.status=='CONFIRMED'}">

											<a
												href="${pageContext.request.contextPath}/cancel-booking/${b.bookingId}"
												class="btn btn-danger btn-sm"> Cancel </a>

										</c:when>

										<c:otherwise>

											<button class="btn btn-secondary btn-sm" disabled>

												Cancelled</button>

										</c:otherwise>

									</c:choose></td>

							</tr>

						</c:forEach>

					</tbody>

				</table>

			</div>

		</div>

	</div>



	

	<footer class="text-center mt-5 text-muted">

		<hr>

		<p>© 2026 Flight Reservation. All rights reserved.</p>

	</footer>


	

	<script>

const rowsPerPage = 8;

const table = document.getElementById("bookingTable");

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

</script>


</body>

</html>