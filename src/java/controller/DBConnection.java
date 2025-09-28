package controller;

import java.sql.*;  // Using 'Connection', 'Statement' and 'ResultSet' classes in java.sql package
import java.util.ArrayList;
import java.util.List;
import model.Food;

public class DBConnection {

    public boolean insertNewFood(Food food) {
        boolean result = false;
        Connection connection = null;
        try {
            // below two lines are used for connectivity.
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/srikai",
                    "root", "1234");

            Statement statement;
            statement = connection.createStatement();

            // สร้าง String nutrient ที่มีค่าสารอาหารต่าง ๆ คั่นด้วย ;
//            String nutrient = "";
//            int nl = food.getNutrients().length();
//            String[] array = food.getNutrients().split(",\\s*");
            // วนลูปสร้างแค่ food.getNutrient().length ลบ 1 เพื่อไม่ให้มี ; ปิดท้าย String
//            for(int i=0; i < nl - 1; i++){
//            nutrient = nutrient + food.getNutrients()[i] + ";";
//            }

            // เพิ่มค่า nutrient ตำแหน่งสุดท้ายเข้าไป
//            nutrient = nutrient + food.getNutrients()[nl-1];
            String query = "INSERT INTO food "
                    + "(name, type, nutrient, spicy, price) "
                    + "VALUES('" 
                    + food.getFoodName()+ "', '"
                    + food.getFoodType()+ "', '"
//                    + nutrient + "','"
                    + food.getNutrients() + "', '"
                    + food.getHotLevel()+ "', "
                    + food.getFoodPrice()+ ")";
            System.out.println("........SQL: " + query);

            int i = statement.executeUpdate(query);	// executeUpdate returns row count ****
            if (i != 0) {
                result = true;
            }
            statement.close();
            connection.close();
        } catch (Exception exception) {
            System.out.println(exception);
        }

        return result;

    }

    public List<Food> retrieveAllFood() {

        List<Food> foods = new ArrayList();
        
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/srikai",
                    "root", "1234");

            Statement statement;
            statement = connection.createStatement();
            ResultSet resultSet;
            resultSet = statement.executeQuery("select * from food");

            String name;
            String type;
            String nutrient;
            String spicy;
            int price;
            while (resultSet.next()) {
                name = resultSet.getString("name").trim();
                type = resultSet.getString("type").trim();
                nutrient = resultSet.getString("nutrient").trim();
                spicy = resultSet.getString("spicy").trim();
                price = resultSet.getInt("price");
                Food food = new Food();
                food.setFoodName(name);
                food.setFoodType(type);
                food.setNutrients(nutrient);
                food.setHotLevel(spicy);
                food.setFoodPrice(price);
                foods.add(food);
            }
            // closs DB connection
            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception exception) {
            System.out.println(exception);
        }

        // return List<Food>
        return foods;
    }


    /*
    https://www.geeksforgeeks.org/java-database-connectivity-with-mysql/
     */
    public void testRetrieve() {
        Connection connection = null;
        try {
            // below two lines are used for connectivity.
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/srikai",
                    "root", "1234");

            Statement statement;
            statement = connection.createStatement();
            ResultSet resultSet;
            resultSet = statement.executeQuery(
                    "select name from food");
            String name;
            while (resultSet.next()) {
                name = resultSet.getString("name").trim();
                System.out.println(" name : " + name);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (Exception exception) {
            System.out.println(exception);
        }
    }

}
