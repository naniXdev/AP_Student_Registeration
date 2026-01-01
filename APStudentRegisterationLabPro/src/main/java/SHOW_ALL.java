import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/show_all")
public class SHOW_ALL extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("""
            <html>
            <head>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        background-color: white;
                    }

                    h2 {
                        text-align: center;
                        margin-top: 40px;
                    }

                    table {
                        margin: 30px auto;
                        border-collapse: collapse;
                    }

                    th, td {
                        padding: 12px 25px;
                        border: none;    
                        text-align: left;
                    }

                    th {
                        font-weight: bold;
                    }
                </style>
            </head>
            <body>
                <h2>Registered Students</h2>
                <table>
                    <tr>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Year</th>
                    </tr>
        """);

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/AP_Student_Registeration?useSSL=false&allowPublicKeyRetrieval=true",
                    "root",
                    "suzuno"
            );

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("year") + "</td>");
                out.println("</tr>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<p>Error loading students</p>");
        }

        out.println("""
                </table>
            </body>
            </html>
        """);
    }
}
