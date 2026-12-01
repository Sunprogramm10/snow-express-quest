<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Застрявший поезд — Пролог</title>
</head>
<body>
    <h2>Пролог</h2>
    <p>
        Ночной экспресс "Северный ветер" остановился высоко в заснеженном перевале из-за схода лавины.
        Сотовой связи нет, пути завалены, а утром выясняется, что из вагона-ресторана исчез единственный спутниковый телефон.
    </p>
    <p>
        В вагоне всего несколько человек и кто-то из них явно не хочет, чтобы помощь пришла вовремя.
    </p>

    <h3>Представьтесь перед началом расследования</h3>
    <form action="${pageContext.request.contextPath}/start" method="post">
        <input type="text" name="playerName" placeholder="Ваше имя" required>
        <button type="submit">Начать расследование</button>
    </form>
</body>
</html>