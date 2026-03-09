<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>

<title>Sign Up</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">


<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css"
	rel="stylesheet">

</head>

<body class="bg-light">

	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-5">

				<div class="card p-4 shadow">

					<h3 class="text-center mb-4">Sign Up</h3>

					<c:if test="${not empty emailError}">
						<div class="alert alert-danger">${emailError}</div>
					</c:if>

					<form:form method="post" action="signup" modelAttribute="user">

						<div class="mb-3">

							<label>Email</label>

							<form:input path="email" cssClass="form-control"
								placeholder="Enter your email" />

							<form:errors path="email" cssClass="text-danger" />

						</div>

						<div class="mb-3">

							<label>Password</label>

							<div class="input-group">

								<form:password path="password" id="passwordField"
									cssClass="form-control" placeholder="Enter password" />

								<span class="input-group-text" style="cursor: pointer"
									onclick="togglePassword()"> <i id="eyeIcon"
									class="bi bi-eye"></i>

								</span>

							</div>

							<form:errors path="password" cssClass="text-danger" />

							<c:if test="${not empty passwordError}">
								<div class="text-danger">${passwordError}</div>
							</c:if>

						</div>

						<div class="mb-3">

							<label>Role</label>

							<form:select path="role" cssClass="form-control">

								<form:option value="">-- Select Role --</form:option>
								<form:option value="USER">User</form:option>
								<form:option value="ADMIN">Admin</form:option>

							</form:select>

							<form:errors path="role" cssClass="text-danger" />

						</div>

						<button class="btn btn-primary w-100">Sign Up</button>

					</form:form>

					<p class="text-center mt-3">

						Already have an account? <a href="login">Login here</a>

					</p>

				</div>

			</div>

		</div>

	</div>

	

	<script>
		function togglePassword() {

			const passwordField = document.getElementById("passwordField");
			const eyeIcon = document.getElementById("eyeIcon");

			if (passwordField.type === "password") {
				passwordField.type = "text";
				eyeIcon.classList.remove("bi-eye");
				eyeIcon.classList.add("bi-eye-slash");
			} else {
				passwordField.type = "password";
				eyeIcon.classList.remove("bi-eye-slash");
				eyeIcon.classList.add("bi-eye");
			}

		}
	</script>

</body>

</html>