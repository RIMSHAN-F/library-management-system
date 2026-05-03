<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books — BITS Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="/books/list" class="brand"><span class="brand-dot"></span>BITS Library</a>
    <a href="/books/list" class="active">Books</a>
    <a href="/authors/list">Authors</a>
    <a href="/books/with-authors">Books + Authors</a>
    <a href="/add-book" class="btn-nav-add">+ Add Book</a>
</nav>

<div class="page">
    <div class="page-header">
        <div>
            <h1>Book catalogue</h1>
            <p><c:out value="${books.size()}"/> titles in the library</p>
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
            <h2>All books</h2>
            <span>Sorted by title</span>
        </div>
        <c:choose>
            <c:when test="${empty books}">
                <div class="empty-state">
                    <p>No books in the catalogue yet.</p>
                    <a href="/add-book" class="btn-primary">Add your first book</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Title</th>
                            <th>Author</th>
                            <th>Genre</th>
                            <th>Year</th>
                            <th>Price</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="book" items="${books}">
                            <tr>
                                <td class="td-title">${book.title}</td>
                                <td>${book.author.name}</td>
                                <td>
                                    <span class="badge badge-${book.genre.toLowerCase().replace('-','').replace(' ','')}">
                                        ${book.genre}
                                    </span>
                                </td>
                                <td class="td-muted">${book.publishedYear}</td>
                                <td>₹${book.price}</td>
                                <td class="action-buttons">
                                    <a href="/books/edit/${book.id}" class="btn-edit">
                                        Edit
                                    </a>

                                    <a href="/books/delete/${book.id}"
                                    class="btn-delete"
                                    onclick="return confirm('WARNING! This will permanently delete the book. This action cannot be undone.')">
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