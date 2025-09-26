<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영상 상세</title>
</head>
<body>
<h1>${video.title}</h1>
<c:if test="${not empty video.thumbnail}">
    <p><img src="${video.thumbnail}" alt="${video.title} 썸네일" style="width:240px;height:135px;object-fit:cover;"></p>
</c:if>
<ul>
    <li>운동 부위: ${video.part}</li>
    <li>난이도: ${video.level}</li>
    <li>재생 시간: ${video.duration}분</li>
    <li>조회수: ${video.hit}</li>
    <li>평균 평점: ${video.avgRating}</li>
    <li>URL: <a href="${video.url}" target="_blank">${video.url}</a></li>
    <li>설명: ${video.description}</li>
</ul>
<c:choose>
    <c:when test="${empty sessionScope.loginMember}">
        <a href="member.do?act=loginform">로그인하고 찜하기</a>
    </c:when>
    <c:otherwise>
        <c:choose>
            <c:when test="${favorite}">
                <form action="favorite.do" method="post" style="display:inline">
                    <input type="hidden" name="act" value="remove">
                    <input type="hidden" name="videoId" value="${video.id}">
                    <input type="hidden" name="redirect" value="video.do?act=detail&id=${video.id}">
                    <button type="submit">찜 취소</button>
                </form>
            </c:when>
            <c:otherwise>
                <form action="favorite.do" method="post" style="display:inline">
                    <input type="hidden" name="act" value="add">
                    <input type="hidden" name="videoId" value="${video.id}">
                    <input type="hidden" name="redirect" value="video.do?act=detail&id=${video.id}">
                    <button type="submit">찜하기</button>
                </form>
            </c:otherwise>
        </c:choose>
    </c:otherwise>
</c:choose>
<a href="video.do?act=editform&id=${video.id}">수정</a>
<form action="video.do" method="post" style="display:inline">
    <input type="hidden" name="act" value="delete">
    <input type="hidden" name="id" value="${video.id}">
    <button type="submit">삭제</button>
</form>
<hr>
<a href="review.do?act=list&videoId=${video.id}">리뷰 목록</a>
<a href="favorite.do?act=list">찜 목록</a>
<a href="video.do?act=list">목록으로</a>
</body>
</html>