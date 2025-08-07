package com.ra.bai02;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

import com.ra.bai02.Entity.Project;

@WebServlet(name = "AddProject", value = "/AddProject")
public class AddProject extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        request.getRequestDispatcher("addProject.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Project project = new Project();
        project.setName(request.getParameter("name"));
        project.setDescription(request.getParameter("desc"));
        project.setImage(request.getParameter("img"));
        int id;
        if(ProjectServlet.projects.isEmpty()){
            id = 1;
        } else {
            id = ProjectServlet.projects.get(ProjectServlet.projects.size() - 1).getId() + 1;
        }
        project.setId(id);
        ProjectServlet.projects.add(project);
        response.sendRedirect("/ProjectServlet");
    }
}