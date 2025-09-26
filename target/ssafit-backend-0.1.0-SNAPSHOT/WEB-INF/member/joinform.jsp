<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 가입</title>
</head>
<body>
<h1>회원 가입</h1>
<form action="member.do" method="post">
    <input type="hidden" name="act" value="join">
    <div>
        <label>이메일 <input type="email" name="email" required></label>
    </div>
    <div>
        <label>비밀번호 <input type="password" name="password" required></label>
    </div>
    <div>
        <label>닉네임 <input type="text" name="nickname" required></label>
    </div>
    <div>
        <label>권한
            <select name="role">
                <option value="USER">USER</option>
                <option value="ADMIN">ADMIN</option>
            </select>
        </label>
    </div>
    <button type="submit">가입</button>
</form>
<a href="member.do?act=list">목록으로</a>
</body>
</html>