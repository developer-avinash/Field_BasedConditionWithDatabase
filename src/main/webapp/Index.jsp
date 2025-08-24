<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Validation Form</title>
<link rel="stylesheet" type="text/css" href="Style.css">
<%
String error = (String) request.getAttribute("error");
String error2 = (String) request.getAttribute("error2");
String error3 = (String) request.getAttribute("error3");

String success = (String) request.getAttribute("msg");


%>
<style>
.error-input {
	border: 3px solid red;
	background-color: rgb(255, 128, 128);
}
</style>
</head>
<body>
	<div class="form-container">
		<h1>Validation Form</h1>
			<%
	if(success != null){
	%>
	 <p style="text-align: center; color: red;"><%= success %></p>
	<% }%>
		<form action="validate" method="post">

			<div class="form-group">
				<label for="f1">Field 1:</label> 
								<%
				if (error != null) {
				%>
				<span>
					<label class="error-message" style="color: red;"> <%=error%></label>
				</span>
				<%
				}
				%>
				<input type="text" id="f1"
					name="f1"
					value="<%=request.getAttribute("f11") != null ? request.getAttribute("f11") : ""%>"
					class="<%=error != null ? "error-input" : ""%>" required>

			</div>

			<div class="form-group">
				<label for="f2">Field 2:</label>
								<%
				if (error2 != null) {
				%>
				<span>
					<label class="error-message" style="color: red;"> <%=error2%></label>
				</span>
				<%
				}
				%>
				 <input type="text" id="f2"
					name="f2"
					value="<%=request.getAttribute("f22") != null ? request.getAttribute("f22") : ""%>"
					class="<%=error2 != null ? "error-input" : ""%>" required>
				
			</div>

			<div class="form-group">
				<label for="f3">Field 3:</label>
								<%
				if (error3 != null) {
				%>
				<span>
					<label class="error-message" style="color: red;"> <%=error3%></label>
				</span>
				<%
				}
				%>
				 <input type="text" id="f3"
					name="f3"
					value="<%=request.getAttribute("f33") != null ? request.getAttribute("f33") : ""%>"
					class="<%=error3 != null ? "error-input" : ""%>" required>
				
			</div>

			<div class="form-group">
				<label for="f4">Field 4:</label> <input type="text" id="f4"
					name="f4"
					value="<%=request.getAttribute("f4") != null ? request.getAttribute("f4") : ""%>">
			</div>

			<div class="form-group">
				<input type="submit" value="Submit" class="submit-button">
			</div>

		</form>
	</div>


<%-- 	<div class="form-container" style="width: 300px; height: 419px;">

		<%
		boolean allSame = request.getAttribute("f11") != null && request.getAttribute("f11").equals(request.getAttribute("f22"))
				&& request.getAttribute("f22").equals(request.getAttribute("f33"))
				&& request.getAttribute("f33").equals(request.getAttribute("f4"));

		if (!allSame) {
		%> --%>
<%-- 		<h2>Output</h2>
		<p>
			Field 1: "<%=request.getAttribute("f11") != null ? request.getAttribute("f11") : ""%>"
		</p>
		<p>
			Field 2: "<%=request.getAttribute("f22") != null ? request.getAttribute("f22") : ""%>"
		</p>
		<p>
			Field 3: "<%=request.getAttribute("f33") != null ? request.getAttribute("f33") : ""%>"
		</p>
		<p>
			Field 4: "<%=request.getAttribute("f4") != null ? request.getAttribute("f4") : ""%>"
		</p> --%>
		<%-- <%
		} else {
		%>
		<h2>Output</h2>
		<p>Field 1: ""</p>
		<p>Field 2: ""</p>
		<p>Field 3: ""</p>
		<p>Field 4: ""</p>
		<%
		}
		%> 
	</div> --%>


	<script>
	<%if (error != null) {%>
	   document.getElementById("f1").focus();
	<%} else if (error2 != null) {%>
	   document.getElementById("f2").focus();
	<%} else if (error3 != null) {%>
	   document.getElementById("f3").focus();
	<%}%>

	</script>
</body>
</html>
