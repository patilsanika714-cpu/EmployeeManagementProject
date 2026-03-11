package controller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/logout")
public class Logout extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false); // do not create new session
        if (session != null) {
            session.invalidate(); // destroy session
        }

        response.sendRedirect("login.jsp"); // back to login
    }
}
