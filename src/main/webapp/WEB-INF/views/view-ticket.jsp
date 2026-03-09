<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>

<title>My Tickets</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">


<style>
body {
	background: #f5f7fb;
}

.ticket-card {
	border-radius: 12px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
	margin-bottom: 25px;
}

.ticket-header {
	background: #0d6efd;
	color: white;
	padding: 10px;
	border-radius: 12px 12px 0 0;
}

.section-title {
	font-weight: bold;
	margin-top: 10px;
}
</style>

</head>

<body>

	<div class="container mt-4">

		<h3 class="mb-4">
			<i class="bi bi-ticket-perforated"></i> My Tickets
		</h3>


		<c:forEach items="${tickets}" var="t">

			<div class="card ticket-card">

				<div class="ticket-header">

					<strong>Flight Ticket</strong> <span class="float-end"> PNR:
						${t.pnrNo} </span>

				</div>

				<div class="card-body">

					<div class="row">

						<div class="col-md-4">

							<p class="section-title">Passenger Information</p>

							<p>
								<b>Name:</b> ${t.passengerName}
							</p>

							<p>
								<b>Gender:</b> ${t.gender}
							</p>

							<p>
								<b>Age:</b> ${t.age}
							</p>

						</div>


						<div class="col-md-4">

							<p class="section-title">Travel Information</p>

							<p>
								<b>Journey Date:</b> ${t.journeyDate}
							</p>

							<p>
								<b>Seat Number:</b> ${t.seatNo}
							</p>

						</div>


						<div class="col-md-4">

							<p class="section-title">Booking Details</p>

							<p>
								<b>Booking ID:</b> ${t.bookingId}
							</p>

							<p>

								<b>Status:</b>

								<c:choose>

									<c:when test="${t.status=='CONFIRMED'}">

										<span class="badge bg-success"> Confirmed </span>

									</c:when>

									<c:otherwise>

										<span class="badge bg-danger"> Cancelled </span>

									</c:otherwise>

								</c:choose>

							</p>

						</div>

					</div>

				</div>

			</div>

		</c:forEach>


		<a
			href="${pageContext.request.contextPath}/user-dashboard/my-bookings"
			class="btn btn-secondary"> Back to My Bookings </a>

	</div>

</body>

</html>