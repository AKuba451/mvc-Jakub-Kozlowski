<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2>Gry</h2>
<table>
    <tr><th>Tytuł</th><th>Producent</th><th>Rok Wydania</th><th></th></tr>
    <c:forEach items="${games}" var="game">
        <tr>
            <td>${game.title}</td>
            <td>${game.producer.name}</td>
            <td>${game.year}</td>
            <td><a
                    href="${pageContext.request.contextPath}/games/details?id=${game.id}">Szczegóły</a></td>
        </tr>
    </c:forEach>
</table>
    <p><a href="${pageContext.request.contextPath}/games/add">Dodaj grę</a></p>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>