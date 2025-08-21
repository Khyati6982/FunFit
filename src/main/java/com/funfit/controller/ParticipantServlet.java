package com.funfit.controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.funfit.model.Participant;
import com.funfit.dao.ParticipantDAO;

@WebServlet("/ParticipantServlet")
public class ParticipantServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("search".equals(action)) {
            handleSearchParticipants(request, response); 
        } else {
            request.getRequestDispatcher("participants.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        ParticipantDAO dao = new ParticipantDAO();

        try {
            if ("add".equals(action)) {
                String name = request.getParameter("name");
                int age = Integer.parseInt(request.getParameter("age"));
                String email = request.getParameter("email");
                String batchId = request.getParameter("batchId");

                Participant participant = new Participant(name, age, email, batchId);

                if (dao.addParticipant(participant)) {
                    response.sendRedirect("participants.jsp"); 
                } else {
                    response.getWriter().write("Error Adding Participant"); 
                }
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                int age = Integer.parseInt(request.getParameter("age"));
                String email = request.getParameter("email");
                String batchId = request.getParameter("batchId");

                Participant participant = new Participant(id, name, age, email, batchId);

                if (dao.updateParticipant(participant)) {
                    response.sendRedirect("participants.jsp");
                } else {
                    response.getWriter().write("Error Updating Participant");
                }
            } else if ("delete".equals(action)) {  
                int id = Integer.parseInt(request.getParameter("id"));
                boolean success = dao.deleteParticipant(id);

                if (success) {
                    response.sendRedirect("participants.jsp"); 
                } else {
                    response.getWriter().write("Error Deleting Participant");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("Error: " + e.getMessage()); 
        }
    }

    private void handleSearchParticipants(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String batchId = request.getParameter("batchId");
        String minAgeStr = request.getParameter("minAge");
        String maxAgeStr = request.getParameter("maxAge");

        Integer minAge = (minAgeStr != null && !minAgeStr.isEmpty()) ? Integer.parseInt(minAgeStr) : null;
        Integer maxAge = (maxAgeStr != null && !maxAgeStr.isEmpty()) ? Integer.parseInt(maxAgeStr) : null;

        ParticipantDAO dao = new ParticipantDAO();
        List<Participant> participants = dao.getParticipantsByQuery(name, batchId, minAge, maxAge);

        request.setAttribute("participants", participants);
        request.getRequestDispatcher("search-participants.jsp").forward(request, response);
    }
}
