<%@ page import="java.sql.*" %>
<%@ page import="bank.management.system.Conn" %>

<%

    if (session.getAttribute("userId") == null) {

        response.sendRedirect("login.jsp");

        return;
    }


    int userId =
            (Integer) session.getAttribute("userId");

%>


<!DOCTYPE html>

<html>

<head>

    <title>Transactions - MyBank</title>

    <link rel="stylesheet"
          href="css/style.css">

    <style>

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            margin-top: 30px;
        }

        th, td {
            padding: 15px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #123c69;
            color: white;
        }

    </style>

</head>


<body>


<nav class="navbar">

    <div class="logo">
        MyBank
    </div>

    <div>

        <a href="dashboard.jsp">
            Dashboard
        </a>

        <a href="logout">
            Logout
        </a>

    </div>

</nav>


<div class="container">

    <h1>
        Transaction History
    </h1>


    <table>

        <tr>

            <th>
                ID
            </th>

            <th>
                Type
            </th>

            <th>
                Amount
            </th>

            <th>
                Date
            </th>

        </tr>


        <%

        try {

            Connection con =
                    Conn.getConnection();


            String sql =
                    "SELECT t.* " +
                    "FROM transactions t " +
                    "JOIN accounts a " +
                    "ON t.account_number = a.account_number " +
                    "WHERE a.user_id = ? " +
                    "ORDER BY t.transaction_date DESC";


            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(1, userId);


            ResultSet rs =
                    pst.executeQuery();


            while (rs.next()) {

        %>


        <tr>

            <td>
                <%= rs.getInt("id") %>
            </td>

            <td>
                <%= rs.getString(
                    "transaction_type") %>
            </td>

            <td>
                ₹ <%= String.format(
                    "%.2f",
                    rs.getDouble("amount")
                ) %>
            </td>

            <td>
                <%= rs.getTimestamp(
                    "transaction_date") %>
            </td>

        </tr>


        <%

            }

            rs.close();
            pst.close();
            con.close();


        } catch (Exception e) {

            e.printStackTrace();

        }

        %>


    </table>

</div>


</body>

</html>