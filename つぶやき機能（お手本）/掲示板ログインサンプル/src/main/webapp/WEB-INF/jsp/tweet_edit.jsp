<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.entity.Tweet"%>
<%
	Tweet tweet			= (Tweet)request.getAttribute("tweet");
	String nicknameErr	= (String)request.getAttribute("nicknameErr");
	String commentErr	= (String)request.getAttribute("commentErr");
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>つぶやきシステム</title>
	<link rel="stylesheet" type="text/css" href="./css/tweet.css"/>
</head>
<body>

	<h1>つぶやき編集</h1>

	<form action="tweet_detail" method="POST">
		<table>
			<tr>
				<td class="title">ニックネーム</td>
				<td><%=tweet.getUser().getNickname() %></td>
			</tr>
			<tr>
				<td class="title">つぶやき内容</td>
				<td>
					<textarea name="comment"><%=tweet.getComment() %></textarea>
					<% if( commentErr.equals("") == false ) { %>
						<div class="err"><%=commentErr %></div>
					<% } %>
				</td>
			</tr>
		</table>
		<input type="hidden" name="process"	value="editEnd"	>
		<input type="hidden" name="tweet_id" value="<%=tweet.getTweetId()%>">
		<input type="submit" value="つぶやき内容編集">
	</form>

	<a href="tweet_detail?tweet_id=<%=tweet.getTweetId()%>">戻る</a><br>
	<a href="tweet_list">つぶやき一覧へ</a><br>


</body>
</html>