<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Author — BITS Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="/books/list" class="brand"><span class="brand-dot"></span>BITS Library</a>
    <a href="/books/list">Books</a>
    <a href="/authors/list" class="active">Authors</a>
    <a href="/books/with-authors">Books + Authors</a>
    <a href="/add-book" class="btn-nav-add">+ Add Book</a>
</nav>

<div class="page">
    <div class="page-header">
        <div>
            <h1>Edit author</h1>
            <p>Update details for <strong>${author.name}</strong></p>
        </div>
    </div>

    <div class="form-page">
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <form action="/authors/update/${author.id}" method="post">
            <div class="form-section">
                <div class="form-section-header"><h2>Author details</h2></div>
                <div class="form-body">
                    <div class="form-group">
                        <label>Full Name *</label>
                        <input type="text" name="name" value="${author.name}" required>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>Nationality</label>
                            <input type="text" name="nationality" value="${author.nationality}">
                        </div>
                        <div class="form-group">
                            <label>Birth Year</label>
                            <input type="number" name="birthYear" value="${author.birthYear}">
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" value="${author.email}">
                    </div>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn-primary">Save changes</button>
                    <a href="/authors/list" class="btn-secondary">Cancel</a>
                </div>
            </div>
        </form>
    </div>
</div>

</body>
</html>