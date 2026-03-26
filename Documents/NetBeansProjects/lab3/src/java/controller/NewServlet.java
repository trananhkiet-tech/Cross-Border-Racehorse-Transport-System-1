/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author USER
 */
@WebServlet("/NewServlet")
public class NewServlet extends HttpServlet {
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
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        String Username ="^(?=.*[a-zA-Z])(?=.*[0-9])[a-zA-Z0-9]{6,}$";
        String rqUsername = request.getParameter("username");
        String passWord = "^[0-9]{6,}$";
        String rqpassWord = request.getParameter("password");
        try ( PrintWriter out = response.getWriter()) {
           if(rqUsername == null || rqpassWord == null){
                    out.println("Vui lòng nhập đủ thông tin!");
                    out.println("<a href='index.html'>Quay lại!</a>");
                }
           
           else if(!rqUsername.matches(Username)){
                    out.println("Tên đăng nhập chưa hợp lệ!");
                    out.println("<a href='index.html'>Quay lại!</a>");
                }
           else if(!rqpassWord.matches(passWord)){
                    out.println("Mật khẩu chưa hợp lệ");
                    out.println("<a href='index.html'>Quay lại!</a>");
                }
                
                
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet NewServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Đăng nhập thành công!</h1>");
            out.println("<h3>Username:" + rqUsername+ "</h3>");
            out.println("<h3>Password:" + rqpassWord+ "</h3>");
            out.println("</body>");
            out.println("</html>");
        }
        response.getWriter().println(rqUsername);
        response.getWriter().println(rqpassWord);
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
