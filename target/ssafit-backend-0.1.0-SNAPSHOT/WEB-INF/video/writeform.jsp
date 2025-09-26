<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영상 등록</title>
</head>
<body>
<h1>영상 등록</h1>
<form action="video.do" method="post">
    <input type="hidden" name="act" value="write">
    <div>
        <label>제목 <input type="text" name="title" required></label>
    </div>
    <div>
        <label>운동 부위 <input type="text" name="part" placeholder="upper / lower / core 등" required></label>
    </div>
    <div>
        <label>난이도 <input type="text" name="level" placeholder="beginner / intermediate / advanced" required></label>
    </div>
    <div>
        <label>재생 시간(분) <input type="number" name="duration" min="1" required></label>
    </div>
    <div>
        <label>URL <input type="url" name="url" required></label>
    </div>
    <div>
        <label>썸네일 URL <input type="url" name="thumbnail" placeholder="https://"></label>
    </div>
    <div>
        <label>설명 <textarea name="description" rows="4"></textarea></label>
    </div>
    <button type="submit">등록</button>
</form>
<a href="video.do?act=list">목록으로</a>
</body>
</html>