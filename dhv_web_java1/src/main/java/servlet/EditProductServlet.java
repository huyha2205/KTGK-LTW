package servlet;

import dao.ProductDAO;
import model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/edit")
public class EditProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        Product product =
                dao.findById(id);

        request.setAttribute(
                "product",
                product
        );

        request.getRequestDispatcher(
                "editProduct.jsp"
        ).forward(
                request,
                response
        );
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(
                request.getParameter("id")
        );

        String name =
                request.getParameter("name");

        double price =
                Double.parseDouble(
                        request.getParameter("price")
                );

        Product p =
                new Product(
                        id,
                        name,
                        price
                );

        dao.update(p);

        response.sendRedirect(util.RedirectUtil.buildUrl(request, "products.jsp"));
    }
}