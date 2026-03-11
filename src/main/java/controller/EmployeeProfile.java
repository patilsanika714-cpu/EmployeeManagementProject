package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeProfile")
public class EmployeeProfile extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3030/advjava",
                "root",
                "root"
            );

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM employeemanagement WHERE emp_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.print("{");
                out.print("\"id\":" + rs.getInt("emp_id") + ",");
                out.print("\"name\":\"" + rs.getString("name") + "\",");
                out.print("\"email\":\"" + rs.getString("email") + "\",");
                out.print("\"phone\":\"" + rs.getString("phone") + "\",");
                out.print("\"department\":\"" + rs.getString("department") + "\",");
                out.print("\"designation\":\"" + rs.getString("designation") + "\",");
                out.print("\"salary\":" + rs.getDouble("salary") + ",");
                out.print("\"joinDate\":\"" + rs.getDate("join_date") + "\"");
                out.print("}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
