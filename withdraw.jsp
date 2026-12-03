<%

    if (session.getAttribute("userId") == null) {

        response.sendRedirect("login.jsp");

        return;
    }

%>

<!DOCTYPE html>

<html>

<head>

    <title>Withdraw - MyBank</title>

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

    <h2>Withdraw Money</h2>


    <% if ("success".equals(
            request.getParameter("status"))) { %>

        <div class="success">
            Withdrawal successful!
        </div>

    <% } %>


    <% if ("error".equals(
            request.getParameter("status"))) { %>

        <div class="error">
            Insufficient balance or invalid amount.
        </div>

    <% } %>


    <form action="withdraw" method="post">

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

            Withdraw Money

        </button>

    </form>

</div>

</body>

</html>