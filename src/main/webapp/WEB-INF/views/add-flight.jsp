<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Add Flight</title>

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

.error {
	color: red;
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
					href="${pageContext.request.contextPath}/admin/dashboard">

						Admin Dashboard </a></li>

				<li class="breadcrumb-item active">Add Flight</li>

			</ol>

		</nav>

	</div>



	<!-- FORM -->

	<div class="container mt-4">

		<div class="card shadow p-4">

			<h3 class="mb-4">Add Flight</h3>

			<form:form method="post"
				action="${pageContext.request.contextPath}/admin/save-flight"
				modelAttribute="flight">


				<!-- ROW 1 -->

				<div class="row">

					<div class="col-md-6">

						<label class="form-label">Flight Number</label>

						<form:input path="flightNumber" class="form-control"
							pattern="[A-Za-z0-9]+"
							title="Flight number must contain letters and numbers" />

						<form:errors path="flightNumber" cssClass="error" />

					</div>


					<div class="col-md-6">

						<label class="form-label">Capacity</label>

						<form:input path="capacity" type="number" min="1" step="1"
							class="form-control" placeholder="Enter capacity" />

						<form:errors path="capacity" cssClass="error" />

					</div>

				</div>



				<!-- ROW 2 -->

				<div class="row mt-3">

					<div class="col-md-6">

						<label class="form-label">Source</label>

						<form:input path="source" class="form-control"
							pattern="[A-Za-z ]+" title="Source must contain letters only" />

						<form:errors path="source" cssClass="error" />

					</div>


					<div class="col-md-6">

						<label class="form-label">Destination</label>

						<form:input path="destination" class="form-control"
							pattern="[A-Za-z ]+"
							title="Destination must contain letters only" />

						<form:errors path="destination" cssClass="error" />

					</div>

				</div>



				<!-- ROW 3 -->

				<div class="row mt-3">

					<div class="col-md-6">

						<label class="form-label">Departure Time</label>

						<form:input path="departureTime" type="time" class="form-control" />

						<form:errors path="departureTime" cssClass="error" />

					</div>


					<div class="col-md-6">

						<label class="form-label">Arrival Time</label>

						<form:input path="arrivalTime" type="time" class="form-control" />

						<form:errors path="arrivalTime" cssClass="error" />

					</div>

				</div>



				<!-- PRICE -->

				<div class="mt-3">

					<label class="form-label">Price Per Seat</label>

					<form:input path="pricePerSeat" type="number" min="1" step="0.01"
						class="form-control" placeholder="Enter price per seat" />

					<form:errors path="pricePerSeat" cssClass="error" />

				</div>



				<!-- BUTTONS -->

				<div class="mt-4">

					<button class="btn btn-success">Add Flight</button>

					<a href="${pageContext.request.contextPath}/admin/dashboard"
						class="btn btn-secondary"> Back to Dashboard </a>

				</div>


			</form:form>

		</div>

	</div>




	<footer class="text-center mt-5 text-muted">

		<hr>

		<p>© 2026 Flight Reservation. All rights reserved.</p>

	</footer>



</body>
</html>