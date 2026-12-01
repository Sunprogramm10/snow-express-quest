<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Застрявший поезд</title>
</head>
<body>
    <h2>${node.questionText}</h2>

    <c:choose>
        <c:when test="${node.type == 'QUESTION'}">
            <form action="${pageContext.request.contextPath}/quest" method="post">
                <c:forEach var="option" items="${node.options}">
                    <div>
                        <label>
                            <input type="radio" name="answer" value="${option.id}" required>
                            ${option.text}
                        </label>
                    </div>
                </c:forEach>
                <br>
                <button type="submit">Ответить</button>
            </form>
        </c:when>

        <c:otherwise>
            <form action="${pageContext.request.contextPath}/quest" method="post">
                <input type="hidden" name="action" value="restart">
                <button type="submit">Начать игру заново</button>
            </form>
        </c:otherwise>
    </c:choose>

    <hr>
    <div style="border: 1px solid #333; padding: 8px; width: fit-content;">
        <strong>Статистика:</strong><br>
        IP address: ${ipAddress}<br>
        Имя в игре: <i>${sessionScope.playerName}</i><br>
        Количество игр: <i>${sessionScope.gamesPlayed}</i>
    </div>
</body>
</html>