<%-- 
    Document   : updateFood
    Created on : Jul 15, 2025, 3:11:13 PM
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
        <h2>แก้ไขอาหาร</h2>
        <form action="addNewFoodServlet">
            ชื่อ: <input type="text" name="FoodName" value="<%= food.getFoodName()%> "><br/>
            ประเภท: <select name="foodType" id="FoodType">
                <option value="ต้ม" <% if ((food.getFoodType()).equals ("ต้ม")) {out.println("selected");} %>>ต้ม</option>
                <option value="ผัด" <% if ((food.getFoodType()).equals ("ผัด")) {out.println("selected");} %>>ผัด</option>
                <option value="แกง" <% if ((food.getFoodType()).equals ("แกง")) {out.println("selected");} %>>แกง</option>
                <option value="ทอง" <% if ((food.getFoodType()).equals ("ทอง")) {out.println("selected");} %>>ทอง</option>
                <option value="ยํา" <% if ((food.getFoodType()).equals ("ยํา")) {out.println("selected");} %>>ยํา</option>
            </select><br/>
            สารอาหาร:<br/>
            <input type="checkbox" id="nutrient" name="nutrient" value="โปรตีน" <% if ((food.getNutrients()).contains("โปรตีน")) {out.println("checked");} %>>โปรตีน<br/>
            <input type="checkbox" id="nutrient" name="nutrient" value="ไขมัน" <% if ((food.getNutrients()).contains("ไขมัน")) {out.println("checked");} %>>ไขมัน<br/>
            <input type="checkbox" id="nutrient" name="nutrient" value="คาร์โบไฮเดรต" <% if ((food.getNutrients()).contains("คาร์โบไฮเดรต")) {out.println("checked");} %>>คาร์โบไฮเดรต<br/>
            <input type="checkbox" id="nutrient" name="nutrient" value="วิตามิน" <% if ((food.getNutrients()).contains("วิตามิน")) {out.println("checked");} %>>วิตามิน<br/>
            รสเผ็ด:<br/>
            <input type="radio" id="hotLevel1" name="hotLevel" value="ไม่เผ็ด" <% if ((food.getHotLevel()).equals("ไม่เผ็ด")) {out.println("checked");} %>>
            <label for="hotLevel1">ไม่เผ็ด</label><br>
            <input type="radio" id="hotLevel2" name="hotLevel" value="เผ็ดน้อย" <% if ((food.getHotLevel()).equals("เผ็ดน้อย")) {out.println("checked");} %>>
            <label for="hotLevel2">เผ็ดน้อย</label><br>
            <input type="radio" id="hotLevel3" name="hotLevel" value="เผ็ดมาก" <% if ((food.getHotLevel()).equals("เผ็ดมาก")) {out.println("checked");} %>>
            <label for="hotLevel3">เผ็ดมาก</label><br>
            ราคา:
            <input type="text" name="foodPrice" value="<%= food.getFoodPrice()%>"><br>
            <input type="submit" value="แก้ไข"><br>
        </form>
    </body>
</html>
