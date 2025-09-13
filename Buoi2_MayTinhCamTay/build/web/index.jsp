<%-- 
    Document   : index
    Created on : Sep 13, 2025, 5:26:19 PM
    Author     : msi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Máy tính cộng trừ nhân chia</h1>
        <form action="calculate" method="GET">
            Num 1:<input type="text" name="num1" value="" /> <br>
            Num 2:<input type="text" name="num2" value="" /> <br>
            <input type="radio" name="pheptinh" value="+" /> + <br>
            <input type="radio" name="pheptinh" value="-" /> - <br>
            <input type="radio" name="pheptinh" value="*" /> * <br>
            <input type="radio" name="pheptinh" value="/" /> / <br>

            <input type="submit" value="CALCULATE" />
        </form>

        <%
            String error = (String) request.getAttribute("error");
            Double result = (Double) request.getAttribute("result");
        %>


        <% if (result != null) {%>
        <h3>Kết quả: <%= result%></h3>
        <% } %>

        <% if (error != null) {%>
        <p style="color:red"><%= error%></p>
        <% }%>



    </body>
</html>
