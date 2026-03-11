package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewEmployee")
public class ViewEmployee extends HttpServlet {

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
                    "SELECT * FROM employeemanagement"
            );
           

            ResultSet rs = ps.executeQuery();

            // Start HTML with embedded CSS
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>IT Employees | Employee Management System</title>");
            out.println("<style>");
            out.println("body { font-family:'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background:#121212; padding:20px; color:#e0e0e0; }");

            /* 🖤 Black heading */
            out.println("h2 { text-align:center; margin-bottom:20px; color:#ffffff; }");

            /* Table */
            out.println("table { width:100%; border-collapse: collapse; background:#1e1e1e; box-shadow:0 0 12px rgba(0,0,0,0.8); }");
            out.println("th, td { padding:10px; border:1px solid #333; text-align:center; color:#e0e0e0; }");

            /* 🖤 Black table header */
            out.println("th { background:#000000; color:#ffffff; }");

            /* Row effects */
            out.println("tr:nth-child(even) { background:#2a2a2a; }");
            out.println("tr:hover { background:#333333; }");

            /* 🖤 Black back button */
            out.println(".back-btn { display:inline-block; margin-top:20px; padding:10px 22px; background:#000000; color:#ffffff; text-decoration:none; border-radius:6px; font-size:16px; transition:0.3s; border:1px solid #444; }");
            out.println(".back-btn:hover { background:#333333; }");

            out.println("</style>");

            out.println("</head>");
            out.println("<body>");
            out.println("<h2> Department Employees</h2>");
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
