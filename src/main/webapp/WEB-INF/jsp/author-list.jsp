<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Authors — BITS Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="/books/list" class="brand"><span class="brand-dot"></span>BITS Library</a>
    <a href="/books/list">Books</a>
    <a href="/authors/list" class="active">Authors</a>
    <a href="/books/with-authors">Books + Authors</a>
    <a href="/authors/new" class="btn-nav-add">+ Add Author</a>
</nav>

<div class="page">
    <div class="page-header">
        <div>
            <h1>Authors</h1>
            <p><c:out value="${authors.size()}"/> registered authors</p>
        </div>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>
    <div class="main-card">
        <div class="main-card-header">
            <h2>All authors</h2>
            <span>Sorted by name</span>
        </div>
        <c:choose>
            <c:when test="${empty authors}">
                <div class="empty-state">
                    <p>No authors registered yet.</p>
                    <a href="/authors/new" class="btn-primary">Add your first author</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Nationality</th>
                            <th>Birth Year</th>
                            <th>Email</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="author" items="${authors}" varStatus="loop">
                            <tr>
                                <td>
                                    <div class="author-row">
                                        <div class="avatar av-${loop.index % 2 == 0 ? 'green' : 'purple'}">
                                            ${author.name.substring(0,1)}
                                        </div>
                                        <span style="font-weight:500">${author.name}</span>
                                    </div>
                                </td>
                                <td class="td-muted">${author.nationality}</td>
                                <td class="td-muted">${author.birthYear}</td>
                                <td class="td-muted">${author.email}</td>
                                <td class="action-buttons">
                                    <a href="/authors/edit/${author.id}" class="btn-edit">
                                    Edit
                                    </a>
                                    <a href="/authors/delete/${author.id}" class="btn-delete" onclick="return confirm('WARNING! This will permanently delete the author and all related books. This action cannot be undone.')">
                                    Delete
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

</body>
</html>