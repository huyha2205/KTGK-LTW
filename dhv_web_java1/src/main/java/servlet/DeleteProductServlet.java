package servlet;

import dao.ProductDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/delete")
public class DeleteProductServlet
        extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        request.getParameter("id")
                );

        ProductDAO dao =
                new ProductDAO();

        dao.delete(id);

      response.sendRedirect(util.RedirectUtil.buildUrl(request, "products.jsp"));
    }
}