<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Book — BITS Library</title>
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
            <h1>Add a book</h1>
            <p>Fill in the details below to add a new title to the catalogue</p>
        </div>
    </div>

    <div class="form-page">
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <form action="/saveBook" method="post">
            <div class="form-section">
                <div class="form-section-header"><h2>Book details</h2></div>
                <div class="form-body">
                    <div class="form-group">
                        <label>Title *</label>
                        <input type="text" name="title" required placeholder="e.g. The Amber Frequency">
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>ISBN</label>
                            <input type="text" name="isbn" placeholder="978-0-000-00000-0">
                        </div>
                        <div class="form-group">
                            <label>Published Year</label>
                            <input type="number" name="publishedYear" placeholder="2018" min="1000" max="2099">
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label>Price (₹)</label>
                            <input type="number" name="price" step="0.01" placeholder="14.99">
                        </div>
                        <div class="form-group">
                            <label>Genre</label>
                            <select name="genre">
                                <option value="">-- Select genre --</option>
                                <option>Fantasy</option>
                                <option>Thriller</option>
                                <option>Sci-fi</option>
                                <option>Fiction</option>
                                <option>Mystery</option>
                                <option>Horror</option>
                                <option>Romance</option>
                                <option>Historical</option>
                            </select>
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Author *</label>
                        <select name="authorId" required>
                            <option value="">-- Select author --</option>
                            <c:forEach var="author" items="${authors}">
                                <option value="${author.id}">${author.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn-primary">Save book</button>
                    <a href="/books/list" class="btn-secondary">Cancel</a>
                </div>
            </div>
        </form>
    </div>
</div>

</body>
</html>