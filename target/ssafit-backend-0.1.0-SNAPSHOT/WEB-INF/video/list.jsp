<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영상 목록</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        img.thumbnail { width: 96px; height: 54px; object-fit: cover; }
        form.filter { margin-bottom: 16px; }
    </style>
</head>
<body>
<h1>영상 목록</h1>
<form class="filter" method="get" action="video.do">
    <input type="hidden" name="act" value="list">
    <label>
        부위
        <select name="part">
            <option value="" ${empty selectedPart ? 'selected' : ''}>전체</option>
            <option value="upper" ${selectedPart == 'upper' ? 'selected' : ''}>상체</option>
            <option value="lower" ${selectedPart == 'lower' ? 'selected' : ''}>하체</option>
            <option value="leg" ${selectedPart == 'leg' ? 'selected' : ''}>다리</option>
            <option value="core" ${selectedPart == 'core' ? 'selected' : ''}>코어</option>
            <option value="full" ${selectedPart == 'full' ? 'selected' : ''}>전신</option>
        </select>
    </label>
    <label>
        정렬
        <select name="sort">
            <option value="" ${empty selectedSort ? 'selected' : ''}>기본</option>
            <option value="popular" ${selectedSort == 'popular' ? 'selected' : ''}>인기순</option>
            <option value="rating" ${selectedSort == 'rating' ? 'selected' : ''}>평점순</option>
        </select>
    </label>
    <button type="submit">검색</button>
    <a href="video.do?act=list">필터 초기화</a>
</form>
<a href="video.do?act=writeform">새 영상 등록</a>
<c:choose>
    <c:when test="${empty videos}">
        <p>검색 조건에 맞는 영상이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>썸네일</th>
                <th>제목</th>
                <th>운동 부위</th>
                <th>난이도</th>
                <th>재생 시간(분)</th>
                <th>조회수</th>
                <th>평균 평점</th>
                <th>상세</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="video" items="${videos}">
                <tr>
                    <td>${video.id}</td>
                    <td>
                        <c:choose>
                            <c:when test="${not empty video.thumbnail}">
                                <img class="thumbnail" src="${video.thumbnail}" alt="${video.title} 썸네일">
                            </c:when>
                            <c:otherwise>
                                -
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${video.title}</td>
                    <td>${video.part}</td>
                    <td>${video.level}</td>
                    <td>${video.duration}</td>
                    <td>${video.hit}</td>
                    <td>${video.avgRating}</td>
                    <td><a href="video.do?act=detail&id=${video.id}">상세 보기</a></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
</body>
</html>