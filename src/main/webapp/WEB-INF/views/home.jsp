<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Flight Reservation System</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css"
	rel="stylesheet">

<style>
body {
	background: radial-gradient(1200px 500px at 20% 10%, rgba(13, 110, 253, .12),
		transparent 60%),
		radial-gradient(900px 450px at 90% 20%, rgba(25, 135, 84, .10),
		transparent 55%), #f6f7fb;
	min-height: 100vh;
}

.glass-card {
	border: 1px solid rgba(0, 0, 0, .06);
	border-radius: 16px;
	box-shadow: 0 10px 30px rgba(0, 0, 0, .08);
}

.card-title-icon {
	width: 38px;
	height: 38px;
	display: inline-flex;
	align-items: center;
	justify-content: center;
	border-radius: 10px;
	background: rgba(13, 110, 253, .10);
	color: #0d6efd;
	margin-right: 10px;
}

.muted-small {
	color: #6c757d;
	font-size: .95rem;
}

.footer {
	color: #9aa0a6;
	font-size: .9rem;
	padding: 22px 0;
}
</style>

</head>

<body>

	

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark sticky-top">

		<div class="container">

			<a class="navbar-brand fw-semibold"
				href="${pageContext.request.contextPath}/"> <i
				class="bi bi-airplane-engines me-2"></i> Flight Reservation

			</a>

			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#mainNav">

				<span class="navbar-toggler-icon"></span>

			</button>

			<div class="collapse navbar-collapse" id="mainNav">

				<ul class="navbar-nav me-auto">

					<li class="nav-item"><a class="nav-link active"
						href="${pageContext.request.contextPath}/"> <i
							class="bi bi-house-door me-1"></i> Home

					</a></li>

				</ul>


				

				<c:choose>

					<c:when test="${sessionScope.loggedUser == null}">

						<div class="d-flex gap-2">

							<a href="${pageContext.request.contextPath}/login"
								class="btn btn-outline-light btn-sm"> <i
								class="bi bi-box-arrow-in-right"></i> Login

							</a> <a href="${pageContext.request.contextPath}/signup"
								class="btn btn-success btn-sm"> <i class="bi bi-person-plus"></i>
								Sign Up

							</a>

						</div>

					</c:when>


					<c:otherwise>

						<div class="d-flex align-items-center text-white">

							<i class="bi bi-person-circle me-2"></i>

							<c:set var="email" value="${sessionScope.loggedUser.email}" />

							${email.substring(0,email.indexOf('@'))} <a
								href="${pageContext.request.contextPath}/logout"
								class="btn btn-outline-light btn-sm ms-3"> Logout </a>

						</div>

					</c:otherwise>

				</c:choose>

			</div>

		</div>

	</nav>


	<div class="container py-5">

		<div class="text-center mb-4">

			<h2 class="fw-bold mb-1">Flight Reservation System</h2>

			<div class="muted-small">Search flights and complete booking in
				minutes.</div>

		</div>


		

		<div class="row justify-content-center">

			<div class="col-lg-8">

				<div class="card glass-card p-4">

					<div class="d-flex align-items-center mb-3">

						<span class="card-title-icon"> <i class="bi bi-search"></i>

						</span>

						<h4 class="mb-0">Search Flights</h4>

					</div>


					<form:form method="post"
						action="${pageContext.request.contextPath}/search"
						modelAttribute="searchFlight">

						<div class="mb-3">

							<label class="form-label"> From </label>

							<form:input path="source" cssClass="form-control"
								placeholder="Enter departure city" />

							<form:errors path="source" cssClass="text-danger" />

						</div>


						<div class="mb-3">

							<label class="form-label"> To </label>

							<form:input path="destination" cssClass="form-control"
								placeholder="Enter destination city" />

							<form:errors path="destination" cssClass="text-danger" />

						</div>


						<button type="submit" class="btn btn-primary">

							<i class="bi bi-arrow-right-circle me-1"></i> Search Flights

						</button>

					</form:form>


					<c:if test="${not empty noFlightsMessage}">

						<div class="alert alert-warning mt-4">

							<b>No Flights Found</b> <br> ${noFlightsMessage}

						</div>

					</c:if>

				</div>

			</div>

		</div>


		<!-- FLIGHT TABLE -->

		<c:if test="${not empty flights}">

			<div class="card glass-card p-4 mt-4">

				<h4 class="mb-3">Available Flights</h4>

				<div class="table-responsive">

					<table class="table table-hover">

						<thead class="table-light">

							<tr>

								<th>Flight</th>

								<th>Route</th>

								<th>Schedule</th>

								<th>Price</th>

								<th class="text-end">Action</th>

							</tr>

						</thead>

						<tbody>

							<c:forEach items="${flights}" var="flight">

								<tr>

									<td class="fw-semibold">${flight.flightNumber}</td>

									<td>${flight.source} → ${flight.destination}</td>

									<td>Dep: ${flight.departureTime} <br> Arr:
										${flight.arrivalTime}

									</td>

									<td>₹ ${flight.pricePerSeat}</td>

									<td class="text-end"><a
										href="${pageContext.request.contextPath}/book/${flight.flightId}"
										class="btn btn-primary btn-sm"> <i
											class="bi bi-ticket-perforated me-1"></i> Book

									</a></td>

								</tr>

							</c:forEach>

						</tbody>

					</table>

				</div>

			</div>

		</c:if>


	

		<div class="footer text-center">

			<hr>

			<span> © 2026 Flight Reservation. All rights reserved. </span>

		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>