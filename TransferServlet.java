package bank.management.system;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {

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


        String receiverAccount =
                request.getParameter(
                        "receiverAccount"
                );


        double amount;

        try {

            amount =
                    Double.parseDouble(
                            request.getParameter("amount")
                    );

            if (amount <= 0) {

                response.sendRedirect(
                        "transfer.jsp?status=error"
                );

                return;
            }

        } catch (Exception e) {

            response.sendRedirect(
                    "transfer.jsp?status=error"
            );

            return;
        }


        Connection con = null;


        try {

            con = Conn.getConnection();

            con.setAutoCommit(false);


            // Get sender account

            String senderSql =
                    "SELECT account_number, balance " +
                    "FROM accounts " +
                    "WHERE user_id = ?";


            PreparedStatement senderPst =
                    con.prepareStatement(senderSql);

            senderPst.setInt(1, userId);


            ResultSet senderRs =
                    senderPst.executeQuery();


            if (!senderRs.next()) {

                con.rollback();

                response.sendRedirect(
                        "transfer.jsp?status=error"
                );

                return;
            }


            String senderAccount =
                    senderRs.getString("account_number");

            double senderBalance =
                    senderRs.getDouble("balance");


            if (senderAccount.equals(
                    receiverAccount)) {

                con.rollback();

                response.sendRedirect(
                        "transfer.jsp?status=error"
                );

                return;
            }


            if (senderBalance < amount) {

                con.rollback();

                response.sendRedirect(
                        "transfer.jsp?status=error"
                );

                return;
            }


            // Check receiver

            String receiverSql =
                    "SELECT account_number " +
                    "FROM accounts " +
                    "WHERE account_number = ?";


            PreparedStatement receiverPst =
                    con.prepareStatement(receiverSql);

            receiverPst.setString(
                    1,
                    receiverAccount
            );


            ResultSet receiverRs =
                    receiverPst.executeQuery();


            if (!receiverRs.next()) {

                con.rollback();

                response.sendRedirect(
                        "transfer.jsp?status=error"
                );

                return;
            }


            // Remove money from sender

            String deductSql =
                    "UPDATE accounts " +
                    "SET balance = balance - ? " +
                    "WHERE account_number = ?";


            PreparedStatement deductPst =
                    con.prepareStatement(deductSql);


            deductPst.setDouble(1, amount);

            deductPst.setString(
                    2,
                    senderAccount
            );


            deductPst.executeUpdate();


            // Add money to receiver

            String addSql =
                    "UPDATE accounts " +
                    "SET balance = balance + ? " +
                    "WHERE account_number = ?";


            PreparedStatement addPst =
                    con.prepareStatement(addSql);


            addPst.setDouble(1, amount);

            addPst.setString(
                    2,
                    receiverAccount
            );


            addPst.executeUpdate();


            // Sender transaction

            String transactionSql =
                    "INSERT INTO transactions " +
                    "(account_number, transaction_type, amount) " +
                    "VALUES (?, ?, ?)";


            PreparedStatement senderTransaction =
                    con.prepareStatement(
                            transactionSql
                    );


            senderTransaction.setString(
                    1,
                    senderAccount
            );

            senderTransaction.setString(
                    2,
                    "Transfer Sent"
            );

            senderTransaction.setDouble(
                    3,
                    amount
            );


            senderTransaction.executeUpdate();


            // Receiver transaction

            PreparedStatement receiverTransaction =
                    con.prepareStatement(
                            transactionSql
                    );


            receiverTransaction.setString(
                    1,
                    receiverAccount
            );

            receiverTransaction.setString(
                    2,
                    "Transfer Received"
            );

            receiverTransaction.setDouble(
                    3,
                    amount
            );


            receiverTransaction.executeUpdate();


            // Complete transaction

            con.commit();


            senderTransaction.close();
            receiverTransaction.close();
            addPst.close();
            deductPst.close();

            receiverRs.close();
            receiverPst.close();

            senderRs.close();
            senderPst.close();

            con.close();


            response.sendRedirect(
                    "transfer.jsp?status=success"
            );


        } catch (Exception e) {

            e.printStackTrace();


            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (Exception ignored) {
            }


            response.sendRedirect(
                    "transfer.jsp?status=error"
            );
        }
    }
}