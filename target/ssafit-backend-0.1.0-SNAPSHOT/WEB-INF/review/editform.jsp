<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>리뷰 수정</title>
</head>
<body>
<h1>리뷰 수정 - ${video.title}</h1>
<form action="review.do" method="post">
    <input type="hidden" name="act" value="edit">
    <input type="hidden" name="id" value="${review.id}">
    <p>회원 ID: ${review.memberId}</p>
    <div>
        <label>평점(1~5) <input type="number" name="rating" value="${review.rating}" min="1" max="5" required></label>
    </div>
    <div>
        <label>내용 <textarea name="content" rows="4" required>${review.content}</textarea></label>
    </div>
    <button type="submit">저장</button>
</form>
<a href="review.do?act=list&videoId=${video.id}">리뷰 목록으로</a>
</body>
</html>