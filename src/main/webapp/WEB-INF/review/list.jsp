<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>리뷰 목록</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        .actions { display: flex; gap: 4px; justify-content: center; }
        .actions form { margin: 0; }
    </style>
</head>
<body>
<h1>리뷰 목록 - ${video.title}</h1>
<a href="video.do?act=detail&id=${video.id}">영상 상세로 돌아가기</a>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>회원 ID</th>
        <th>평점</th>
        <th>내용</th>
        <th>작성일</th>
        <th>수정일</th>
        <th>관리</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="review" items="${reviews}">
        <tr>
            <td>${review.id}</td>
            <td>${review.memberId}</td>
            <td>${review.rating}</td>
            <td style="text-align:left;">${review.content}</td>
            <td>${review.createdAt}</td>
            <td>${review.updatedAt}</td>
            <td>
                <div class="actions">
                    <a href="review.do?act=editform&id=${review.id}">수정</a>
                    <form action="review.do" method="post">
                        <input type="hidden" name="act" value="delete">
                        <input type="hidden" name="id" value="${review.id}">
                        <input type="hidden" name="videoId" value="${video.id}">
                        <button type="submit">삭제</button>
                    </form>
                </div>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<hr>
<h2>리뷰 작성</h2>
<form action="review.do" method="post">
    <input type="hidden" name="act" value="write">
    <input type="hidden" name="videoId" value="${video.id}">
    <div>
        <label>회원 ID <input type="number" name="memberId" required></label>
    </div>
    <div>
        <label>평점(1~5) <input type="number" name="rating" min="1" max="5" required></label>
    </div>
    <div>
        <label>내용 <textarea name="content" rows="4" required></textarea></label>
    </div>
    <button type="submit">등록</button>
</form>
</body>
</html>