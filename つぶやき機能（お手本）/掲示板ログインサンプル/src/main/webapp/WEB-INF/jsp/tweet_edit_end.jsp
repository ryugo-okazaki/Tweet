<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.entity.Tweet"%>
<%
	Tweet tweet 		= (Tweet)request.getAttribute("tweet");
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>つぶやきシステム</title>
	<link rel="stylesheet" type="text/css" href="./css/tweet.css"/>
</head>
<body>

	<h1>以下の内容でつぶやきを編集しました</h1>
	<table>
		<tr>
			<td class="title">ニックネーム</td>
			<td><%=tweet.getUser().getNickname() %></td>
		</tr>
		<tr>
			<td class="title">つぶやき内容</td>
			<td><%=tweet.getCommentBR() %></td>
		</tr>
	</table>

	<a href="tweet_detail?tweet_id=<%=tweet.getTweetId()%>">つぶやき詳細へ戻る</a><br>
	<a href="tweet_list">つぶやき一覧へ</a><br>

</body>
</html>