<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="myhobby" method="post">
		<h1>취미를 선택하거나 입력하세요.</h1>
		<input name="hobbies" placeholder="취미를 입력하세요">
		<input type="checkbox" name="hobbies" value="축구⚽"> 축구⚽
		<input type="checkbox" name="hobbies" value="야구⚾"> 야구⚾
		<input type="checkbox" name="hobbies" value="게임🎮"> 게임🎮
		<input type="checkbox" name="hobbies" value="독서📚"> 독서📚
		<button>확인</button>
	</form>
	
</body>
</html>