package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewIT")
public class ViewIT extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3030/advjava",
                    "root",
                    "root"
            );

            PreparedStatement ps = con.prepareStatement(
            	    "SELECT * FROM employeemanagement WHERE department = ? ORDER BY emp_id ASC"
            	);
            ps.setString(1, "IT");

            ResultSet rs = ps.executeQuery();

            // Start HTML with embedded CSS
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>IT Employees | Employee Management System</title>");
            out.println("<style>");
            out.println("body { font-family:'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background:#f4f6f9; padding:20px; }");
            out.println("h2 { text-align:center; margin-bottom:20px; color:#333; }");

            out.println("table { width:100%; border-collapse: collapse; background:#fff; box-shadow:0 0 10px rgba(0,0,0,0.1); }");
            out.println("th, td { padding:10px; border:1px solid #ccc; text-align:center; }");

            /* ✅ GREEN HEADER */
            out.println("th { background:#28a745; color:white; }");

            out.println("tr:nth-child(even) { background:#f2f2f2; }");
            out.println("tr:hover { background:#e9f7ef; }");

            /* ✅ GREEN BACK BUTTON */
            out.println(".back-btn { display:inline-block; margin-top:20px; padding:10px 20px; background:#28a745; color:white; text-decoration:none; border-radius:6px; font-size:16px; transition:0.3s; }");
            out.println(".back-btn:hover { background:#1e7e34; }");

            out.println("</style>");

            out.println("</head>");
            out.println("<body>");
            out.println("<h2>IT Department Employees</h2>");
            out.println("<table>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Department</th>");
            out.println("<th>Designation</th>");
            out.println("<th>Salary</th>");
            out.println("<th>Join Date</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("emp_id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("phone") + "</td>");
                out.println("<td>" + rs.getString("department") + "</td>");
                out.println("<td>" + rs.getString("designation") + "</td>");
                out.println("<td>" + rs.getDouble("salary") + "</td>");
                out.println("<td>" + rs.getDate("join_date") + "</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");
            out.println("<center><a href='ViewDahboard.html' class='back-btn'>⬅ Back to Department Dashboard</a></center>");
            out.println("</body>");
            out.println("</html>");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:red; text-align:center;'>Error fetching HR employees.</p>");
        }
    }
}
