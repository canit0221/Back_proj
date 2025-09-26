<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>로그인</title>
</head>
<body>
<h1>로그인</h1>
<c:if test="${not empty error}">
    <p style="color: red;">${error}</p>
</c:if>
<form action="member.do" method="post">
    <input type="hidden" name="act" value="login">
    <div>
        <label>이메일 <input type="email" name="email" required></label>
    </div>
    <div>
        <label>비밀번호 <input type="password" name="password" required></label>
    </div>
    <button type="submit">로그인</button>
</form>
</body>
</html>
