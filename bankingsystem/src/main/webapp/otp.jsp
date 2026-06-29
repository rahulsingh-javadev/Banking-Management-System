<!DOCTYPE html>
<html>
<head>
    <title>OTP Verification</title>
</head>
<body>

<h2>OTP Verification</h2>

<h3>
Your OTP:
<%= request.getAttribute("generatedOtp") %>
</h3>

<form action="VerifyOTPServlet" method="post">

    <input type="text" name="otp" placeholder="Enter OTP" required>

    <button type="submit">
        Verify OTP
    </button>

</form>

</body>
</html>