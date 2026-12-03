package bank.management.system;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");


        String sql =
                "SELECT * FROM users " +
                "WHERE email = ? AND password = ?";


        try {

            Connection con =
                    Conn.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, email);
            pst.setString(2, password);

            ResultSet rs =
                    pst.executeQuery();


            if (rs.next()) {

                HttpSession session =
                        request.getSession();

                session.setAttribute(
                        "userId",
                        rs.getInt("id")
                );

                session.setAttribute(
                        "fullName",
                        rs.getString("full_name")
                );

                session.setAttribute(
                        "email",
                        rs.getString("email")
                );


                response.sendRedirect(
                        "dashboard.jsp"
                );

            } else {

                response.sendRedirect(
                        "login.jsp?error=true"
                );
            }


            rs.close();
            pst.close();
            con.close();


        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    "login.jsp?error=true"
            );
        }
    }
}