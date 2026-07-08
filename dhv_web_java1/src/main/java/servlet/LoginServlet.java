package servlet;

import dao.UserDAO;
import util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet
        extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        String hash =
                PasswordUtil.hashPassword(password);

        System.out.println("Gia tri bam:" + hash);

        UserDAO dao =
                new UserDAO();

        boolean check =
                dao.login(username, hash);

        if (check) {

           String host = request.getHeader("X-Forwarded-Host");
                 String proto = request.getHeader("X-Forwarded-Proto");
                 response.sendRedirect(
                proto + "://" + host + "/products.jsp"
                );
                //response.sendRedirect("products.jsp"

        } else {

            response.getWriter().println("Sai tai khoan hoac mat khau");

        }
    }
}