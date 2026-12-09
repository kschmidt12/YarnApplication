package controller;

import entity.Project;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import util.AuthHelper;

import javax.servlet.ServletException;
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
            throws ServletException, IOException {

        Project project = AuthHelper.getUserProject(req, resp);

        if (project == null) {
            return;
        }

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        projectDao.delete(project);

        logger.info("Project ID {} deleted by user ID {}",
                project.getId(), project.getUser().getId());

        resp.sendRedirect("viewProject");
    }
}