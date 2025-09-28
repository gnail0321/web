<%-- 
    Document   : ShowUpdatedFood
    Created on : Jul 15, 2025, 2:11:02 PM
    Author     : SciLab
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import ="model.Food"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            Food food = (Food) session.getAttribute("food");
        %>
        <h3>ขัอมูลอาหาร</h3>
        ชื่อ: <%= food.getFoodName()%> <br/> 
        ประเภท: <%= food.getFoodType() %> <br/> 
        สารอาหาร: 
        <%= food.getNutrients()%><br/> 
        รสเผ็ด: 
        <%= food.getHotLevel()%><br/> 
        ราคา:
        <%= food.getFoodPrice()%><br/> 
        <a href="updateFood.jsp">แก้ไขอาหาร</a>
        <a href="RetrieveAllFood">ดูอาหาร</a>
    </body>
</html>
