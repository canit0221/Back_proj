<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 목록</title>
</head>
<body>
<h1>회원 목록</h1>
<a href="member.do?act=joinform">회원 등록</a>
<table border="1" cellpadding="6">
    <thead>
    <tr>
        <th>ID</th>
        <th>이메일</th>
        <th>닉네임</th>
        <th>상태</th>
        <th>권한</th>
        <th>가입일</th>
        <th>상세</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="member" items="${members}">
        <tr>
            <td>${member.id}</td>
            <td>${member.email}</td>
            <td>${member.nickname}</td>
            <td>${member.status}</td>
            <td>${member.role}</td>
            <td>${member.createdAt}</td>
            <td><a href="member.do?act=detail&id=${member.id}">상세 보기</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>