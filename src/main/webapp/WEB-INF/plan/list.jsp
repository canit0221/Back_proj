<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>운동 계획</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        td.note { text-align: left; }
    </style>
</head>
<body>
<h1>운동 계획</h1>
<form method="get" action="plan.do">
    <input type="hidden" name="act" value="list">
    <label>월 선택 <input type="month" name="month" value="${selectedMonth}"></label>
    <button type="submit">조회</button>
    <a href="plan.do?act=list">전체</a>
</form>
<a href="plan.do?act=createform">새 계획 등록</a>
<c:choose>
    <c:when test="${empty plans}">
        <p>등록된 계획이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr>
                <th>날짜</th>
                <th>운동 유형</th>
                <th>메모</th>
                <th>관리</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="plan" items="${plans}">
                <tr>
                    <td>${plan.scheduleDate}</td>
                    <td>${plan.workoutType}</td>
                    <td class="note">${plan.note}</td>
                    <td>
                        <c:url value="plan.do" var="editUrl">
                            <c:param name="act" value="editform"/>
                            <c:param name="id" value="${plan.id}"/>
                            <c:if test="${not empty selectedMonth}">
                                <c:param name="month" value="${selectedMonth}"/>
                            </c:if>
                        </c:url>
                        <a href="${editUrl}">수정</a>
                        <form action="plan.do" method="post" style="display:inline">
                            <input type="hidden" name="act" value="delete">
                            <input type="hidden" name="id" value="${plan.id}">
                            <input type="hidden" name="month" value="${selectedMonth}">
                            <button type="submit">삭제</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
<a href="index.jsp">홈으로</a>
</body>
</html>