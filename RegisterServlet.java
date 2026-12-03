package bank.management.system;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String fullName =
            request.getParameter("fullName");

    String email =
            request.getParameter("email");

    String phone =
            request.getParameter("phone");

    String password =
            request.getParameter("password");


    try {

        Connection con =
                Conn.getConnection();

        con.setAutoCommit(false);


        // Insert user

        String userSql =
                "INSERT INTO users " +
                "(full_name, email, phone, password) " +
                "VALUES (?, ?, ?, ?)";

        PreparedStatement userPst =
                con.prepareStatement(
                        userSql,
                        java.sql.Statement.RETURN_GENERATED_KEYS
                );

        userPst.setString(1, fullName);
        userPst.setString(2, email);
        userPst.setString(3, phone);
        userPst.setString(4, password);

        userPst.executeUpdate();


        // Get generated user ID

        ResultSet keys =
                userPst.getGeneratedKeys();

        int userId = 0;

        if (keys.next()) {

            userId =
                    keys.getInt(1);
        }


        // Generate account number

        String accountNumber =
                String.valueOf(
                        1000000000L
                        + (long)(Math.random() * 900000000L)
                );


        // Create account

        String accountSql =
                "INSERT INTO accounts " +
                "(user_id, account_number, balance, account_type) " +
                "VALUES (?, ?, ?, ?)";


        PreparedStatement accountPst =
                con.prepareStatement(accountSql);


        accountPst.setInt(
                1,
                userId
        );

        accountPst.setString(
                2,
                accountNumber
        );

        accountPst.setDouble(
                3,
                0.00
        );

        accountPst.setString(
                4,
                "Savings"
        );


        accountPst.executeUpdate();


        con.commit();


        accountPst.close();
        keys.close();
        userPst.close();
        con.close();


        response.sendRedirect(
                "login.jsp?registered=true"
        );


    } catch (Exception e) {

        e.printStackTrace();

        response.sendRedirect(
                "register.jsp?error=true"
        );
    }
}
}
