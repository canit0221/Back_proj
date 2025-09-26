<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        td.nickname { text-align: left; }
    </style>
</head>
<body>
<h1>${title}</h1>
<nav>
    <a href="follow.do?act=followings">팔로잉 목록</a> |
    <a href="follow.do?act=followers">팔로워 목록</a>
</nav>
<c:choose>
    <c:when test="${empty followList}">
        <p>표시할 목록이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>이메일</th>
                <th>닉네임</th>
                <th>팔로우 시작일</th>
                <th>상세</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="item" items="${followList}">
                <tr>
                    <td>${item.member.id}</td>
                    <td>${item.member.email}</td>
                    <td class="nickname">${item.member.nickname}</td>
                    <td>${item.createdAt}</td>
                    <td><a href="member.do?act=detail&id=${item.member.id}">프로필</a></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
<a href="member.do?act=list">회원 목록으로</a>
</body>
</html>