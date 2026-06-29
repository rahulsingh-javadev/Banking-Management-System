<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Banking System Login</title>
    <link rel="stylesheet" href="loginstyle.css">
</head>
<body>

    <div class="container">

        <div class="bank-logo">🏦</div>

        <h1>Bank Login</h1>

        <form action="LoginServlet" method="post">

            <div class="input-group">
                <label>User ID</label>
                <input type="text" name="userId" placeholder="Enter User ID" required>
            </div>

            <div class="input-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Enter Password" required>
            </div>

            <button type="button" class="otp-btn" onclick="generateOTP()">
                Generate OTP
            </button>
            
        </form>
        <form>

            <div class="input-group">
                <label>OTP</label>
                <input type="text" name="otp" placeholder="Enter OTP" required>
            </div>

            <button type="submit" class="login-btn">
                Login Securely
            </button>

            <div class="links">
                <a href="#">Forgot Password?</a>
            </div>

            <div class="security-note">
                🔒 Protected by Two-Factor Authentication
            </div>

        </form>

    </div>

    <script>
        function generateOTP() {
            alert("OTP Sent Successfully!");
        }
    </script>

</body>
</html>