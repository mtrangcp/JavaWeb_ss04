<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết bàn ăn</title>
    <style>
        .info { margin: 20px 0; padding: 15px; border: 1px solid #ddd; border-radius: 5px; }
        .error { color: red; font-weight: bold; }
        .status-trong { color: green; font-weight: bold; }
        .status-dung { color: red; font-weight: bold; }
    </style>
</head>
<body>
<h1>Chi tiết bàn ăn</h1>

<c:if test="${not empty error}">
    <div class="error">Lỗi: ${error}</div>
</c:if>

<c:if test="${not empty table}">
    <div class="info">
        <p><strong>ID bàn:</strong> ${table.id}</p>
        <p><strong>Tên bàn:</strong> ${table.tableName}</p>
        <p><strong>Sức chứa:</strong> ${table.capacity} người</p>
        <p><strong>Trạng thái:</strong>
            <span class="${table.status == 'Trống' ? 'status-trong' : 'status-dung'}">${table.status}</span>
        </p>
    </div>

    <form action="${pageContext.request.contextPath}/tables/update-status" method="post" style="display:inline">
        <input type="hidden" name="id" value="${table.id}">
        <c:choose>
            <c:when test="${table.status == 'Trống'}">
                <input type="hidden" name="status" value="Đang sử dụng">
                <button type="submit">Nhận bàn</button>
            </c:when>
            <c:otherwise>
                <input type="hidden" name="status" value="Trống">
                <button type="submit">Trả bàn</button>
            </c:otherwise>
        </c:choose>
    </form>

    <form action="${pageContext.request.contextPath}/tables/delete/${table.id}" method="post" style="display:inline"
          onsubmit="return confirm('Bạn có chắc muốn xóa bàn này?');">
        <button type="submit" style="background-color:#dc3545; color:white">Xóa bàn</button>
    </form>
</c:if>

<br><br>
<a href="${pageContext.request.contextPath}/tables/list">Quay lại danh sách bàn</a>
</body>
</html>