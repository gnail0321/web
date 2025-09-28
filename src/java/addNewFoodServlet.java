/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import controller.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Food;

/**
 *
 * @author User
 */
@WebServlet(urlPatterns = {"/addNewFoodServlet"})
public class addNewFoodServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String foodName = request.getParameter("FoodName");
        String foodType = request.getParameter("foodType");
        String nutrient[] = request.getParameterValues("nutrient");
        String hotLevel = request.getParameter("hotLevel");
        int foodPrice = Integer.parseInt(request.getParameter("foodPrice"));
        PrintWriter out =response.getWriter();
        String nutrients = "";
        for(String n : nutrient){
            nutrients += n+"; ";
        }
        
        Food food = new Food();
        food.setFoodName(foodName);
        food.setFoodType(foodType);
        food.setNutrients(nutrients);
        food.setHotLevel(hotLevel);
        food.setFoodPrice(foodPrice);
        HttpSession session = request.getSession();
        if(session != null){
            session.removeAttribute("food");
        }
        session.setAttribute("food", food);
        //response.sendRedirect("EditFoodServlet");
            
        /*out.println("<html><body>ชื่ออาหาร: "+ foodName
                + "<br/>ประเภทอาหาร: " + foodType
                + "<br/>สารอาหาร: " + nutrients
                + "<br/>รสเผ็ด: " + hotLevel
                + "<br/>ราคา: " + foodPrice
                + "<br/><a href=\"EditFoodServlet\">แก้ไขอาหาร</a> "
                + "</body></html>"); */
        //response.sendRedirect("EditFoodServlet");
        DBConnection dbConnection = new DBConnection();
        dbConnection.insertNewFood(food);
        response.sendRedirect("ShowUpdatedFood.jsp");
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}