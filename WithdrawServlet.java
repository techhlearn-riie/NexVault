package bank.management.system;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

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

            amount =
                    Double.parseDouble(
                            request.getParameter("amount")
                    );

            if (amount <= 0) {

                response.sendRedirect(
                        "withdraw.jsp?status=error"
                );

                return;
            }

        } catch (Exception e) {

            response.sendRedirect(
                    "withdraw.jsp?status=error"
            );

            return;
        }


        try {

            Connection con =
                    Conn.getConnection();


            String checkSql =
                    "SELECT account_number, balance " +
                    "FROM accounts WHERE user_id = ?";


            PreparedStatement checkPst =
                    con.prepareStatement(checkSql);

            checkPst.setInt(1, userId);


            ResultSet rs =
                    checkPst.executeQuery();


            if (rs.next()) {

                String accountNumber =
                        rs.getString("account_number");

                double balance =
                        rs.getDouble("balance");


                if (balance < amount) {

                    response.sendRedirect(
                            "withdraw.jsp?status=error"
                    );

                    return;
                }


                String updateSql =
                        "UPDATE accounts " +
                        "SET balance = balance - ? " +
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
                        "Withdraw"
                );

                transactionPst.setDouble(
                        3,
                        amount
                );


                transactionPst.executeUpdate();


                transactionPst.close();
                updatePst.close();


                response.sendRedirect(
                        "withdraw.jsp?status=success"
                );

            } else {

                response.sendRedirect(
                        "withdraw.jsp?status=error"
                );
            }


            rs.close();
            checkPst.close();
            con.close();


        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    "withdraw.jsp?status=error"
            );
        }
    }
}