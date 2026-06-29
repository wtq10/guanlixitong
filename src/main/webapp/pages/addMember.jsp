<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>新增会员</title>
</head>
<body>
<h2>新增健身会员</h2>
<form action="${pageContext.request.contextPath}/member/add" method="post">
    <table>
        <tr>
            <td>姓名：</td>
            <td><input type="text" name="name"></td>
        </tr>
        <tr>
            <td>手机号：</td>
            <td><input type="text" name="phone"></td>
        </tr>
        <tr>
            <td>年龄：</td>
            <td><input type="number" name="age"></td>
        </tr>
        <tr>
            <td>会员卡类型：</td>
            <td>
                <select name="cardType">
                    <option value="月卡">月卡</option>
                    <option value="季卡">季卡</option>
                    <option value="年卡">年卡</option>
                </select>
            </td>
        </tr>
        <tr>
            <td>到期时间：</td>
            <td><input type="date" name="expireTime"></td>
        </tr>
        <tr>
            <td colspan="2"><input type="submit" value="提交保存"></td>
        </tr>
    </table>
</form>
</body>
</html>