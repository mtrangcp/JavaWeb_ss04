<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý bàn ăn</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .message { color: green; font-weight: bold; }
        .error { color: red; font-weight: bold; }
        button { padding: 5px 10px; margin: 2px; cursor: pointer; }
        .status-trong { background-color: #d4edda; }
        .status-dung { background-color: #f8d7da; }
    </style>
</head>
<body>
<h1>Quản lý bàn ăn - Nhà hàng</h1>

<form action="${pageContext.request.contextPath}/tables/list" method="get">
    <label>Lọc bàn theo sức chứa (tối thiểu):</label>
    <input type="number" name="cap" value="${currentCapacity}" min="0">
    <button type="submit">Tìm kiếm</button>
</form>

<br>

<c:if test="${not empty message}">
    <div class="message">${message}</div>
</c:if>
<c:if test="${not empty error}">
    <div class="error">${error}</div>
</c:if>

<br>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên bàn</th>
        <th>Sức chứa</th>
        <th>Trạng thái</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${tables}" var="t">
        <tr class="${t.status == 'Trống' ? 'status-trong' : 'status-dung'}">
            <td>${t.id}</td>
            <td>
                <a href="${pageContext.request.contextPath}/tables/view/${t.id}">${t.tableName}</a>
            </td>
            <td>${t.capacity} người</td>
            <td>${t.status}</td>
            <td>
                <%--      Nhận bàn / Trả bàn          --%>
                <form action="${pageContext.request.contextPath}/tables/update-status" method="post" style="display:inline">
                    <input type="hidden" name="id" value="${t.id}">
                    <c:choose>
                        <c:when test="${t.status == 'Trống'}">
                            <input type="hidden" name="status" value="Đang sử dụng">
                            <button type="submit" style="background-color:#28a745; color:white">Nhận bàn</button>
                        </c:when>
                        <c:otherwise>
                            <input type="hidden" name="status" value="Trống">
                            <button type="submit" style="background-color:#ffc107">Trả bàn</button>
                        </c:otherwise>
                    </c:choose>
                </form>

                <form action="${pageContext.request.contextPath}/tables/delete/${t.id}" method="post" style="display:inline"
                      onsubmit="return confirm('Bạn có chắc muốn xóa bàn này?');">
                    <button type="submit" style="background-color:#dc3545; color:white">Xóa</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty tables}">
        <tr>
            <td colspan="5" style="text-align:center">Không có bàn nào phù hợp</td>
        </tr>
    </c:if>
    </tbody>
</table>

<br>
<p><a href="${pageContext.request.contextPath}/tables/list">Xem tất cả bàn</a></p>
</body>
</html>