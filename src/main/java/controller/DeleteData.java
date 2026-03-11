package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteData")
public class DeleteData extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        String empIdStr = request.getParameter("emp_id");

        if (empIdStr == null || empIdStr.isEmpty()) {
            response.getWriter().print("error");
            return;
        }

        int emp_id = Integer.parseInt(empIdStr);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3030/advjava",
                    "root",
                    "root"
            );

            String sql = "DELETE FROM employeemanagement WHERE emp_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, emp_id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.getWriter().print("success");
            } else {
                response.getWriter().print("error");
            }

            conn.close();   // ✅ MISSING SEMICOLON FIXED

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("error");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
