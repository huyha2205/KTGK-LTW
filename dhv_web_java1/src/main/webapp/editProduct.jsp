<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Product" %>

<%
Product p =
(Product) request.getAttribute("product");
%>

<html>
<head>
<meta charset="UTF-8">
<title>Sửa sản phẩm</title>
</head>
<body>

<h2>Sửa sản phẩm</h2>

<form action="edit" method="post">

<input type="hidden"
       name="id"
       value="<%=p.getId()%>">

Tên:

<input type="text"
       name="name"
       value="<%=p.getName()%>">

<br><br>

Giá:

<input type="text"
       name="price"
       value="<%=p.getPrice()%>">

<br><br>

<input type="submit"
       value="Cập nhật">

</form>

</body>
</html>