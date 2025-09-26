<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 상세</title>
</head>
<body>
<h1>회원 상세</h1>
<ul>
    <li>ID: ${member.id}</li>
    <li>이메일: ${member.email}</li>
    <li>닉네임: ${member.nickname}</li>
    <li>상태: ${member.status}</li>
    <li>권한: ${member.role}</li>
    <li>가입일: ${member.createdAt}</li>
</ul>
<c:if test="${not empty sessionScope.loginMember && !self}">
    <c:choose>
        <c:when test="${following}">
            <form action="follow.do" method="post" style="display:inline">
                <input type="hidden" name="act" value="unfollow">
                <input type="hidden" name="memberId" value="${member.id}">
                <input type="hidden" name="redirect" value="member.do?act=detail&id=${member.id}">
                <button type="submit">팔로우 취소</button>
            </form>
        </c:when>
        <c:otherwise>
            <form action="follow.do" method="post" style="display:inline">
                <input type="hidden" name="act" value="follow">
                <input type="hidden" name="memberId" value="${member.id}">
                <input type="hidden" name="redirect" value="member.do?act=detail&id=${member.id}">
                <button type="submit">팔로우</button>
            </form>
        </c:otherwise>
    </c:choose>
</c:if>
<c:if test="${self}">
    <p>
        <a href="follow.do?act=followings">내 팔로잉 보기</a> |
        <a href="follow.do?act=followers">내 팔로워 보기</a>
    </p>
</c:if>
<a href="member.do?act=editform&id=${member.id}">회원 정보 수정</a>
<form action="member.do" method="post" style="display:inline">
    <input type="hidden" name="act" value="deactivate">
    <input type="hidden" name="id" value="${member.id}">
    <button type="submit">비활성화</button>
</form>
<a href="member.do?act=list">목록으로</a>
</body>
</html>