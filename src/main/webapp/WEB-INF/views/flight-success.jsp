<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Flight Added</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>

<body class="bg-light">

	<div class="container mt-5">

		<div class="card shadow p-4 text-center">

			<h3 class="text-success">Flight Added Successfully</h3>

			<p>

				Flight <b>${flightNumber}</b> has been added successfully.

			</p>

			<a href="${pageContext.request.contextPath}/admin/dashboard"
				class="btn btn-primary mt-3"> Back to Dashboard </a>

		</div>

	</div>

</body>

</html>