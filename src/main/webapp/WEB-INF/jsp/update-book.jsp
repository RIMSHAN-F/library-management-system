<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Book BITS Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="/books/list" class="brand"><span class="brand-dot"></span>BITS Library</a>
    <a href="/books/list">Books</a>
    <a href="/authors/list">Authors</a>
    <a href="/books/with-authors">Books + Authors</a>
    <a href="/authors/new" class="btn-nav-add">+ Add Author</a>
</nav>

<div class="page">
    <div class="page-header">
        <div>
            <h1>Edit book</h1>
            <p>Update the details for <strong>${book.title}</strong></p>
        </div>
    </div>

    <div class="form-page">
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <form action="/books/update/${book.id}" method="post">
            <div class="form-section">
                <div class="form-section-header"><h2>Book details</h2></div>
                <div class="form-body">
                    <div class="form-group">
                        <label>Title *</label>
                        <input type="text" name="title" value="${book.title}" required>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>ISBN</label>
                            <input type="text" name="isbn" value="${book.isbn}">
                        </div>
                        <div class="form-group">
                            <label>Published Year</label>
                            <input type="number" name="publishedYear" value="${book.publishedYear}">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>Price (₹)</label>
                            <input type="number" name="price" step="0.01" value="${book.price}">
                        </div>
                        <div class="form-group">
                            <label>Genre</label>
                            <select name="genre">
                                <c:forEach var="g" items="${'Fantasy,Thriller,Sci-fi,Fiction,Mystery,Horror,Romance,Historical'.split(',')}">
                                    <option <c:if test="${g == book.genre}">selected</c:if>>${g}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Author *</label>
                        <select name="authorId" required>
                            <c:forEach var="author" items="${authors}">
                                <option value="${author.id}"
                                    <c:if test="${author.id == book.author.id}">selected</c:if>>
                                    ${author.name}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn-primary">Save changes</button>
                    <a href="/books/list" class="btn-secondary">Cancel</a>
                </div>
            </div>
        </form>
    </div>
</div>

</body>
</html>