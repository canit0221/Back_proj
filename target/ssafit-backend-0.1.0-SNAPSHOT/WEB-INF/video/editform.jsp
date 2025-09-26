<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영상 수정</title>
</head>
<body>
<h1>영상 수정</h1>
<c:if test="${not empty video.thumbnail}">
    <p>현재 썸네일<br><img src="${video.thumbnail}" alt="${video.title} 썸네일" style="width:200px;height:112px;object-fit:cover;"></p>
</c:if>
<form action="video.do" method="post">
    <input type="hidden" name="act" value="edit">
    <input type="hidden" name="id" value="${video.id}">
    <div>
        <label>제목 <input type="text" name="title" value="${video.title}" required></label>
    </div>
    <div>
        <label>운동 부위 <input type="text" name="part" value="${video.part}" required></label>
    </div>
    <div>
        <label>난이도 <input type="text" name="level" value="${video.level}" required></label>
    </div>
    <div>
        <label>재생 시간(분) <input type="number" name="duration" value="${video.duration}" min="1" required></label>
    </div>
    <div>
        <label>URL <input type="url" name="url" value="${video.url}" required></label>
    </div>
    <div>
        <label>썸네일 URL <input type="url" name="thumbnail" value="${video.thumbnail}" placeholder="https://"></label>
    </div>
    <div>
        <label>설명 <textarea name="description" rows="4">${video.description}</textarea></label>
    </div>
    <button type="submit">저장</button>
</form>
<a href="video.do?act=detail&id=${video.id}">상세 보기</a>
</body>
</html>