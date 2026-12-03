<!DOCTYPE html>
<html>

<head>

    <title>Login - MyBank</title>

    <link rel="stylesheet"
          href="css/style.css">

</head>

<body>

<nav class="navbar">

    <div class="logo">
        MyBank
    </div>

    <div>
        <a href="index.jsp">Home</a>
        <a href="register.jsp">Register</a>
    </div>

</nav>


<div class="form-container">

    <h2>Login</h2>


    <% if ("true".equals(request.getParameter("registered"))) { %>

        <div class="success">
            Registration successful!
            Please login.
        </div>

    <% } %>


    <% if ("true".equals(request.getParameter("error"))) { %>

        <div class="error">
            Invalid email or password.
        </div>

    <% } %>


    <form action="login" method="post">

        <div class="form-group">

            <label>Email</label>

            <input
                type="email"
                name="email"
                required>

        </div>


        <div class="form-group">

            <label>Password</label>

            <input
                type="password"
                name="password"
                required>

        </div>


        <button
            type="submit"
            class="btn">

            Login

        </button>

    </form>


    <p style="margin-top:20px;text-align:center;">

        Don't have an account?

        <a href="register.jsp">
            Register
        </a>

    </p>

</div>

</body>

</html>