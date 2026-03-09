<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	String mail = (String)request.getAttribute("mail");
	String pass = (String)request.getAttribute("pass");
	String error = (String)request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>つぶやきシステム</title>
	<link rel="stylesheet" type="text/css" href="./css/tweet.css"/>
</head>
<body>

	<h1>ログイン</h1>

	<form action="./login" method="POST">
		<table>
			<tr>
				<td class="title">メールアドレス</td>
				<td><input type="text" name="mail" value="<%=mail %>" placeholder="メールアドレスを入力して下さい"></td>
			</tr>
			<tr>
				<td class="title">パスワード</td>
				<td><input type="password" name="pass" value="<%=pass %>" placeholder="パスワード"></td>
			</tr>
		</table>
		<% if( error.equals("") == false ) { %>
			<div class="err"><%=error %></div>
		<% } %>
		<input type="hidden" name="process"	value="login"	>
		<input type="submit" value="ログイン">
	</form>

	<p>
		ログイン情報<br>
		inu@animal.com / inu<br>
		neko@animal.com / neko<br>
		usagi@animal.com / usagi<br>
		degu@animal.com / degu<br>
	</p>

</body>
</html>