package controller;

import entity.Project;
import entity.User;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Handles deleting projects belonging to the logged-in user.
 * Verifies authentication and project ownership before deletion.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/deleteProjects"})
public class DeleteProjects extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Deletes the selected project after validating the project ID
     * and verifying that it belongs to the logged-in user.
     *
     * @param req the HTTP request containing the project ID
     * @param resp the HTTP response
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            logger.warn("Unauthenticated user attempted to delete a project");
            resp.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        int projectId;

        try {
            projectId = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid project ID submitted by user ID {}", userId);
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        Project project = projectDao.getById(projectId);

        // Verify the project belongs to the logged-in user
        if (project == null || project.getUser().getId() != userId) {
            logger.warn("User ID {} attempted to delete unavailable project ID {}",
                    userId, projectId);
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        projectDao.delete(project);

        logger.info("Project ID {} deleted by user ID {}", projectId, user.getId());

        resp.sendRedirect("viewProject");
    }
}