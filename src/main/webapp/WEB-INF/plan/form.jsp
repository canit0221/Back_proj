<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>운동 계획 ${action == "edit" ? "수정" : "등록"}</title>
</head>
<body>
<h1>운동 계획 ${action == "edit" ? "수정" : "등록"}</h1>
<form action="plan.do" method="post">
    <input type="hidden" name="act" value="${action}">
    <c:if test="${action == 'edit'}">
        <input type="hidden" name="id" value="${plan.id}">
    </c:if>
    <input type="hidden" name="month" value="${param.month}">
    <div>
        <label>날짜 <input type="date" name="scheduleDate" value="${plan.scheduleDate}"></label>
    </div>
    <div>
        <label>운동 유형 <input type="text" name="workoutType" value="${plan.workoutType}" required></label>
    </div>
    <div>
        <label>메모 <textarea name="note" rows="4">${plan.note}</textarea></label>
    </div>
    <button type="submit">저장</button>
</form>
<c:url value="plan.do" var="listUrl">
    <c:param name="act" value="list"/>
    <c:if test="${not empty param.month}">
        <c:param name="month" value="${param.month}"/>
    </c:if>
</c:url>
<a href="${listUrl}">목록으로</a>
</body>
</html>