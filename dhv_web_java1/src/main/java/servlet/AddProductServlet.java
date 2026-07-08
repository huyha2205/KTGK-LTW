package servlet;

import dao.ProductDAO;
import model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/add")
public class AddProductServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");

        double price = Double.parseDouble(
                request.getParameter("price")
        );

        Product p = new Product(0, name, price);

        ProductDAO dao = new ProductDAO();

        dao.insert(p);

        response.sendRedirect(
                util.RedirectUtil.buildUrl(request, "products.jsp")
        );
    }
}