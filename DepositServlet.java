package bank.management.system;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession()
                .getAttribute("userId") == null) {

            response.sendRedirect("login.jsp");

            return;
        }


        int userId =
                (Integer) request.getSession()
                .getAttribute("userId");


        double amount;

        try {

            amount = Double.parseDouble(
                    request.getParameter("amount")
            );

            if (amount <= 0) {

                response.sendRedirect(
                        "deposit.jsp?error=true"
                );

                return;
            }

        } catch (Exception e) {

            response.sendRedirect(
                    "deposit.jsp?error=true"
            );

            return;
        }


        try {

            Connection con =
                    Conn.getConnection();


            String accountSql =
                    "SELECT account_number " +
                    "FROM accounts WHERE user_id = ?";


            PreparedStatement accountPst =
                    con.prepareStatement(accountSql);

            accountPst.setInt(1, userId);


            ResultSet rs =
                    accountPst.executeQuery();


            if (rs.next()) {

                String accountNumber =
                        rs.getString("account_number");


                String updateSql =
                        "UPDATE accounts " +
                        "SET balance = balance + ? " +
                        "WHERE user_id = ?";


                PreparedStatement updatePst =
                        con.prepareStatement(updateSql);


                updatePst.setDouble(1, amount);
                updatePst.setInt(2, userId);

                updatePst.executeUpdate();


                String transactionSql =
                        "INSERT INTO transactions " +
                        "(account_number, transaction_type, amount) " +
                        "VALUES (?, ?, ?)";


                PreparedStatement transactionPst =
                        con.prepareStatement(
                                transactionSql
                        );


                transactionPst.setString(
                        1,
                        accountNumber
                );

                transactionPst.setString(
                        2,
                        "Deposit"
                );

                transactionPst.setDouble(
                        3,
                        amount
                );


                transactionPst.executeUpdate();


                transactionPst.close();
                updatePst.close();


                response.sendRedirect(
                        "deposit.jsp?success=true"
                );

            } else {

                response.sendRedirect(
                        "deposit.jsp?error=true"
                );
            }


            rs.close();
            accountPst.close();
            con.close();


        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    "deposit.jsp?error=true"
            );
        }
    }
}