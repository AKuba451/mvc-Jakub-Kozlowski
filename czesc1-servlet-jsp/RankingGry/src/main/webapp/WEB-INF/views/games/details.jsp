<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" isELIgnored="false" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2>${game.title}</h2>
<p>Producent: ${game.producer.name}</p>
<p>Rok wydania: ${game.year}</p>
<p>Status: ${game.out ? 'wydana' : 'niewydana'}</p>
<a href="${pageContext.request.contextPath}/games">Powrót do listy</a>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
