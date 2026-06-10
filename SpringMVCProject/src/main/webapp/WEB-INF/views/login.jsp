<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<h1>Login Form </h1>

<form:form action="login" method="post" modelAttribute="LoginForm">
	UserId : <br/>
	<form:input path="uid"/> <br/> <br/>
	Password: </br>
	<form:input path="pwd"/> <br/> <br/> 
	
	<button type="submit">Login</button>
	
	</form:form>