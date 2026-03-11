package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddEmployee")
public class AddEmployee extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String department = request.getParameter("department");
        String designation = request.getParameter("designation");
        double salary = Double.parseDouble(request.getParameter("salary"));
        Date joinDate = Date.valueOf(request.getParameter("join_date"));

        try {
            // Load driver and connect
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3030/advjava",
                    "root",
                    "root"
            );

            // Prepare SQL
            String sql = "INSERT INTO employeemanagement " +
                    "(name, email, phone, department, designation, salary, join_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, department);
            ps.setString(5, designation);
            ps.setDouble(6, salary);
            ps.setDate(7, joinDate);

            ps.executeUpdate();
            conn.close();

            // Redirect back to form with success
            response.sendRedirect("AddEmp.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
