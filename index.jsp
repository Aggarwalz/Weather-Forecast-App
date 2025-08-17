<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Weather Result</title>
    <link rel="stylesheet" href="style.css">
    <script src="myScript.js" defer></script>
</head>
<body>
<div class="mainContainer">

    <!-- Search Form -->
    <form action="MyServlet" method="post" class="searchInput">
        <input type="text" placeholder="Enter City Name" name="city" required />
        <button type="submit"><i class="fa-solid fa-magnifying-glass"></i></button>
    </form>

    <!-- Error Handling -->
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color:red; text-align:center;"><%= error %></p>
    <%
        }
    %>

    <!-- Weather Data -->
    <%
        String city = (String) request.getAttribute("city");
        String condition = (String) request.getAttribute("condition");
        String description = (String) request.getAttribute("description");
        Double temperature = (Double) request.getAttribute("temperature");
        Integer humidity = (Integer) request.getAttribute("humidity");
        Double windSpeed = (Double) request.getAttribute("windSpeed");

        if (city != null) {
    %>
    <div class="cityDetails">
        <h2><%= city %></h2>
        <p>Condition: <%= condition %> (<%= description %>)</p>
        <p class="temp">Temperature: <%= temperature %> °C</p>
        <p>Humidity: <%= humidity %>%</p>
        <p>Wind Speed: <%= windSpeed %> m/s</p>
    </div>
    <input type="hidden" id="wc" value="<%= condition %>">
    <div class="weatherIcon">
        <img id="weather-icon" alt="Weather Icon">
    </div>
    <%
        }
    %>
</div>
</body>
</html>
