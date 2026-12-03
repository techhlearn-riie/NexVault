<%

    if (session.getAttribute("userId") == null) {

        response.sendRedirect("login.jsp");

        return;
    }

%>

<!DOCTYPE html>

<html>

<head>

    <title>Transfer - MyBank</title>

    <link rel="stylesheet"
          href="css/style.css">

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


<div class="form-container">

    <h2>Transfer Money</h2>


    <% if ("success".equals(
            request.getParameter("status"))) { %>

        <div class="success">
            Money transferred successfully!
        </div>

    <% } %>


    <% if ("error".equals(
            request.getParameter("status"))) { %>

        <div class="error">
            Transfer failed.
            Check account number and balance.
        </div>

    <% } %>


    <form action="transfer" method="post">


        <div class="form-group">

            <label>
                Receiver Account Number
            </label>

            <input
                type="text"
                name="receiverAccount"
                required>

        </div>


        <div class="form-group">

            <label>
                Amount
            </label>

            <input
                type="number"
                name="amount"
                min="1"
                step="0.01"
                required>

        </div>


        <button
            type="submit"
            class="btn">

            Transfer Money

        </button>


    </form>

</div>

</body>

</html>