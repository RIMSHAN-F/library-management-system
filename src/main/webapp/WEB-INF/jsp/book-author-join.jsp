<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books + Authors — BITS Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="/books/list" class="brand"><span class="brand-dot"></span>BITS Library</a>
    <a href="/books/list">Books</a>
    <a href="/authors/list">Authors</a>
    <a href="/books/with-authors" class="active">Books + Authors</a>
    <a href="/add-book" class="btn-nav-add">+ Add Book</a>
</nav>

<div class="page">
    <div class="page-header">
        <div>
            <h1>Books with authors</h1>
            <p>Combined view via INNER JOIN query</p>
        </div>
    </div>

    <div class="main-card">
        <div class="main-card-header">
            <h2>Full catalogue</h2>
            <span>Books joined with author data</span>
        </div>
        <table>
            <thead>
                <tr>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Year</th>
                    <th>Price</th>
                    <th>Author</th>
                    <th>Nationality</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${booksWithAuthors}">
                    <tr>
                        <td class="td-title">${item.bookTitle}</td>
                        <td>
                            <span class="badge badge-${item.genre.toLowerCase().replace('-','').replace(' ','')}">
                                ${item.genre}
                            </span>
                        </td>
                        <td class="td-muted">${item.publishedYear}</td>
                        <td>₹${item.price}</td>
                        <td>${item.authorName}</td>
                        <td class="td-muted">${item.nationality}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>