<!DOCTYPE html>
<html>

<head>

    <title>Register - MyBank</title>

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
        <a href="login.jsp">Login</a>
    </div>

</nav>


<div class="form-container">

    <h2>Create Bank Account</h2>

    <% if (request.getParameter("error") != null) { %>

        <div class="error">
            Registration failed.
            Email may already exist.
        </div>

    <% } %>


    <form action="register" method="post">

        <div class="form-group">

            <label>Full Name</label>

            <input
                type="text"
                name="fullName"
                required>

        </div>


        <div class="form-group">

            <label>Email</label>

            <input
                type="email"
                name="email"
                required>

        </div>


        <div class="form-group">

            <label>Phone Number</label>

            <input
                type="text"
                name="phone"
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

            Register

        </button>

    </form>

</div>

</body>

</html>