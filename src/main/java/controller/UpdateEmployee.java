package controller;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateEmployee")
public class UpdateEmployee extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int empId = Integer.parseInt(request.getParameter("emp_id"));
        String department = request.getParameter("department");
        String designation = request.getParameter("designation");

        response.setContentType("text/plain");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3030/advjava","root","root"); // make sure DB/port is correct

            // Update department and designation by ID
            String updateQuery = "UPDATE employeemanagement SET department=?, designation=? WHERE emp_id=?";
            PreparedStatement ps = conn.prepareStatement(updateQuery);
            ps.setString(1, department);
            ps.setString(2, designation);
            ps.setInt(3, empId);

            int rowsUpdated = ps.executeUpdate();
            ps.close();
            conn.close();

            if(rowsUpdated > 0){
                response.getWriter().write("success");
            } else {
                response.getWriter().write("notfound");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("error");
        }
    }
}
