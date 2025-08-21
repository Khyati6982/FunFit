package com.funfit.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.funfit.dao.BatchDAO;
import com.funfit.model.Batch;

@WebServlet("/BatchServlet")
public class BatchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("batches.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        BatchDAO dao = new BatchDAO();

        try {
            if ("add".equals(action)) {
                String batchId = request.getParameter("batchId");
                String batchName = request.getParameter("batchName");
                String startDate = request.getParameter("startDate");
                String endDate = request.getParameter("endDate");

                Batch batch = new Batch(batchId, batchName, startDate, endDate);

                if (dao.addBatch(batch)) {
                    response.sendRedirect("batches.jsp"); 
                } else {
                    response.getWriter().write("Error Creating Batch");
                }
            } else if ("update".equals(action)) {
                String batchId = request.getParameter("batchId");
                String batchName = request.getParameter("batchName");
                String startDate = request.getParameter("startDate");
                String endDate = request.getParameter("endDate");

                Batch batch = new Batch(batchId, batchName, startDate, endDate);

                if (dao.updateBatch(batch)) {
                    response.sendRedirect("batches.jsp");
                } else {
                    response.getWriter().write("Error Updating Batch");
                }
            } else if ("delete".equals(action)) {  
                String batchId = request.getParameter("batchId");
                boolean success = dao.deleteBatch(batchId);

                if (success) {
                    response.sendRedirect("batches.jsp"); 
                } else {
                    response.getWriter().write("Error Deleting Batch");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("Error: " + e.getMessage()); 
        }
    }
}
