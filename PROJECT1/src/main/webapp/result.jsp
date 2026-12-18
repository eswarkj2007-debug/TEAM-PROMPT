<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.regex.Matcher" %>
<%@ page import="java.util.regex.Pattern" %>

<%
    String message = (String) request.getAttribute("message");
    String result = (String) request.getAttribute("result");

    String prediction = "Unknown";
    String hamProbability = "0";
    String spamProbability = "0";

    if (result != null) {

        Pattern pattern = Pattern.compile(
            "\"prediction\"\\s*:\\s*\"([^\"]+)\""
        );
        Matcher matcher = pattern.matcher(result);

        if (matcher.find()) {
            prediction = matcher.group(1);
        }

        pattern = Pattern.compile(
            "\"ham_probability\"\\s*:\\s*([0-9.]+)"
        );
        matcher = pattern.matcher(result);

        if (matcher.find()) {
            hamProbability = matcher.group(1);
        }

        pattern = Pattern.compile(
            "\"spam_probability\"\\s*:\\s*([0-9.]+)"
        );
        matcher = pattern.matcher(result);

        if (matcher.find()) {
            spamProbability = matcher.group(1);
        }
    }

    // Escape user input before displaying it in HTML
    String safeMessage = "";

    if (message != null) {
        safeMessage = message
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SMS Prediction Result</title>
</head>

<body>

    <h1>SMS Spam Detector Result</h1>

    <h3>Entered Message:</h3>

    <p><%= safeMessage %></p>

    <hr>

    <h2>Prediction: <%= prediction %></h2>

    <h3>HAM Probability: <%= hamProbability %>%</h3>

    <h3>SPAM Probability: <%= spamProbability %>%</h3>

    <br>

    <a href="index.html">
        <button type="button">Check Another Message</button>
    </a>

</body>
</html>