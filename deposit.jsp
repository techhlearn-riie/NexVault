<%

    if (session.getAttribute("userId") == null) {

        response.sendRedirect("login.jsp");

        return;
    }

%>

<!DOCTYPE html>

<html>

<head>

    <title>Deposit - MyBank</title>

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

    <h2>Deposit Money</h2>


    <% if ("true".equals(
            request.getParameter("success"))) { %>

        <div class="success">
            Money deposited successfully!
        </div>

    <% } %>


    <% if ("true".equals(
            request.getParameter("error"))) { %>

        <div class="error">
            Invalid amount.
        </div>

    <% } %>


    <form action="deposit" method="post">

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

            Deposit Money

        </button>

    </form>

</div>


</body>

</html