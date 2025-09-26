<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>찜 목록</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        td.title { text-align: left; }
        img.thumbnail { width: 96px; height: 54px; object-fit: cover; }
    </style>
</head>
<body>
<h1>찜한 영상 목록</h1>
<a href="video.do?act=list">영상 목록으로</a>
<c:choose>
    <c:when test="${empty favorites}">
        <p>찜한 영상이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr>
                <th>추가일</th>
                <th>썸네일</th>
                <th>제목</th>
                <th>부위</th>
                <th>난이도</th>
                <th>관리</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="item" items="${favorites}">
                <tr>
                    <td>${item.createdAt}</td>
                    <td>
                        <c:choose>
                            <c:when test="${not empty item.video.thumbnail}">
                                <img class="thumbnail" src="${item.video.thumbnail}" alt="${item.video.title}">
                            </c:when>
                            <c:otherwise>-</c:otherwise>
                        </c:choose>
                    </td>
                    <td class="title"><a href="video.do?act=detail&id=${item.video.id}">${item.video.title}</a></td>
                    <td>${item.video.part}</td>
                    <td>${item.video.level}</td>
                    <td>
                        <form action="favorite.do" method="post">
                            <input type="hidden" name="act" value="remove">
                            <input type="hidden" name="videoId" value="${item.video.id}">
                            <input type="hidden" name="redirect" value="favorite.do?act=list">
                            <button type="submit">삭제</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
</body>
</html>