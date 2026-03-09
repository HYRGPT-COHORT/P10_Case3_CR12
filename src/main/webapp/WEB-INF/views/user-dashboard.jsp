<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

<head>

<title>User Dashboard</title>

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

.dashboard-card {
	border-radius: 15px;
	box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
	transition: 0.3s;
}

.dashboard-card:hover {
	transform: translateY(-5px);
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
					href="${pageContext.request.contextPath}/">Home</a></li>

				<li class="breadcrumb-item active">User Dashboard</li>

			</ol>

		</nav>

	</div>

	

	<div class="container mt-4">

		<h3 class="mb-4">

			<i class="bi bi-speedometer2"></i> My Dashboard

		</h3>

		<div class="row">

			

			<div class="col-md-6">

				<div class="card dashboard-card p-4">

					<h5>

						<i class="bi bi-ticket-perforated"></i> My Bookings

					</h5>

					<p class="text-muted">View your booked flight tickets.</p>

					<a
						href="${pageContext.request.contextPath}/user-dashboard/my-bookings"
						class="btn btn-primary"> View My Bookings </a>

				</div>

			</div>

			

			<div class="col-md-6">

				<div class="card dashboard-card p-4">

					<h5>

						<i class="bi bi-search"></i> Search Flights

					</h5>

					<p class="text-muted">Search and book new flights.</p>

					<a href="${pageContext.request.contextPath}/"
						class="btn btn-success"> Search Flights </a>

				</div>

			</div>

		</div>

	</div>

	

	<footer class="text-center mt-5 text-muted">

		<hr>

		<p>© 2026 Flight Reservation. All rights reserved.</p>

	</footer>

</body>

</html>