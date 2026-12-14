<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2><c:out value="${game.title}"/></h2>
<p>Producent: <c:out value="${game.producer.name}"/></p>
<p>Rok wydania: <c:out value="${game.year}"/></p>
<p>Status:
    <c:choose>
        <c:when test="${game.out}">dostępna</c:when>
        <c:otherwise>Nie dostępna</c:otherwise>
    </c:choose>
</p>
<c:url var="editUrl" value="/games/edit"><c:param name="id" value="${game.id}"/></c:url>
<a href="${editUrl}">Edytuj</a> · <a href="<c:url value='/games'/>">Powrót do listy</a>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>