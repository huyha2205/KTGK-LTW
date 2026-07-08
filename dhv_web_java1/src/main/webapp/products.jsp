<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="model.Product" %>
<%@ page import="dao.ProductDAO" %>

<html>
<head>
<meta charset="UTF-8">
<title>Danh sách sản phẩm</title>
</head>
<body>

<h2>Danh sách sản phẩm</h2>

<a href="addProduct.jsp">
Thêm sản phẩm
</a>

<br><br>

<%
// Lấy dữ liệu trực tiếp, không cần đi qua servlet /products nữa
ProductDAO dao = new ProductDAO();
List<Product> list = dao.getAll();

if (list == null || list.isEmpty()) {
%>
    <p>Chưa có sản phẩm nào.</p>
<%
} else {
%>

<table border="1">

<tr>
    <th>ID</th>
    <th>Tên</th>
    <th>Giá</th>
    <th>Chức năng</th>
</tr>

<%
for(Product p : list){
%>

<tr>

<td><%=p.getId()%></td>

<td><%=p.getName()%></td>

<td><%=p.getPrice()%></td>

<td>

<a href="edit?id=<%=p.getId()%>">
Sửa
</a>

|

<a href="delete?id=<%=p.getId()%>"
onclick="return confirm('Bạn có chắc muốn xóa?')">
Xóa
</a>

</td>

</tr>

<%
}
%>

</table>

<%
}
%>

</body>
</html>