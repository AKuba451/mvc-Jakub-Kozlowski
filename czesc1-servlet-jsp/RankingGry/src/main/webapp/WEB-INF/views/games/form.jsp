<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<c:choose>
    <c:when test="${empty game}">
        <h2>Dodaj grę</h2>
        <c:url var="action" value="/games/add"/>
    </c:when>
    <c:otherwise>
        <h2>Edytuj grę</h2>
        <c:url var="action" value="/games/edit"/>
    </c:otherwise>
</c:choose>

<form method="post" action="${action}">
    <c:if test="${not empty game}">
        <input type="hidden" name="id" value="${game.id}">
    </c:if>

    <label>Tytuł
        <input name="title" value="<c:out value='${not empty param.title ? param.title : game.title}'/>">
    </label>
    <c:if test="${not empty errors.title}"><span class="error">${errors.title}</span></c:if>

    <c:set var="selectedProducer" value="${not empty param.producerId ? param.producerId : game.producer.id}"/>
    <label>Producent
        <select name="producerId">
            <option value="">-- wybierz --</option>
            <c:forEach items="${producers}" var="p">
                <option value="${p.id}" ${selectedProducer == p.id ? 'selected' : ''}>
                    <c:out value="${p.name}"/>
                </option>
            </c:forEach>
        </select>
    </label>
    <c:if test="${not empty errors.producerId}"><span class="error">${errors.producerId}</span></c:if>

    <label>Rok wydania
        <input name="year" value="<c:out value='${not empty param.year ? param.year : game.year}'/>">
    </label>
    <c:if test="${not empty errors.year}"><span class="error">${errors.year}</span></c:if>

    <label style="display: flex; align-items: center; gap: 8px; margin: 10px 0;">
        <input type="checkbox" name="out" style="width: auto; margin: 0;" ${empty game or game.out ? 'checked' : ''}>
        Dostępna
    </label>

    <button type="submit">Zapisz</button>
    <a href="<c:url value='/games'/>">Anuluj</a>
</form>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>