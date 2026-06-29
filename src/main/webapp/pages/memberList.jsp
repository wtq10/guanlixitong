<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- 标准可用JSTL核心标签库地址 --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>健身会员列表</title>
</head>
<body>
<h2>健身会员管理列表</h2>
<a href="${pageContext.request.contextPath}/member/toAdd">新增会员</a>
<table border="1" width="800">
    <tr>
        <th>编号</th>
        <th>姓名</th>
        <th>手机号</th>
        <th>年龄</th>
        <th>卡类型</th>
        <th>到期时间</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${memberList}" var="m">
        <tr>
            <td>${m.id}</td>
            <td>${m.name}</td>
            <td>${m.phone}</td>
            <td>${m.age}</td>
            <td>${m.cardType}</td>
            <td>${m.expireTime}</td>
            <td>
                <a href="${pageContext.request.contextPath}/member/delete?id=${m.id}" onclick="return confirm('确定要删除该会员吗？')">删除</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>