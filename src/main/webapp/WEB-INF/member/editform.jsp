<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원 정보 수정</title>
</head>
<body>
<h1>회원 정보 수정</h1>
<form action="member.do" method="post">
    <input type="hidden" name="act" value="edit">
    <input type="hidden" name="id" value="${member.id}">
    <div>
        <label>이메일 <input type="email" name="email" value="${member.email}" required></label>
    </div>
    <div>
        <label>비밀번호(변경 시 입력) <input type="password" name="password" placeholder="변경하지 않으려면 비워두세요"></label>
    </div>
    <div>
        <label>닉네임 <input type="text" name="nickname" value="${member.nickname}" required></label>
    </div>
    <div>
        <label>상태
            <select name="status">
                <option value="ACTIVE" ${member.status == 'ACTIVE' ? 'selected' : ''}>ACTIVE</option>
                <option value="INACTIVE" ${member.status == 'INACTIVE' ? 'selected' : ''}>INACTIVE</option>
            </select>
        </label>
    </div>
    <div>
        <label>권한
            <select name="role">
                <option value="USER" ${member.role == 'USER' ? 'selected' : ''}>USER</option>
                <option value="ADMIN" ${member.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
            </select>
        </label>
    </div>
    <button type="submit">저장</button>
</form>
<a href="member.do?act=detail&id=${member.id}">상세 보기</a>
</body>
</html>