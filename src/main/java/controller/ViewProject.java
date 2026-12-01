package controller;

import entity.User;
import entity.Project;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Displays projects belonging to the logged-in user.
 * Verifies authentication and retrieves only projects
 * associated with the current user.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/viewProject"})
public class ViewProject extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Retrieves the authenticated user's projects and forwards
     * the results to the project inventory JSP.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            logger.warn("Unauthenticated user attempted to view projects");
            resp.sendRedirect("index.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        GenericDao<User> userDao = new GenericDao<>(User.class);
        User user = userDao.getById(userId);

        if (user == null) {
            logger.warn("User ID {} was not found in the database", userId);
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);

        List<Project> projects = projectDao.findByPropertyEqual("user", user);

        logger.debug("Retrieved {} project records for user ID {}",
                projects.size(), userId);

        req.setAttribute("projects", projects);
        req.getRequestDispatcher("/viewProject.jsp").forward(req, resp);
    }
}