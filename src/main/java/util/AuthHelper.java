package util;

import entity.Project;
import entity.User;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import entity.Yarn;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import persistence.GenericDao;

/**
 * Provides reusable authentication and ownership verification
 * methods for controllers.
 *
 * @author Katie Schmidt
 */
public class AuthHelper {

    private static final Logger logger =
            LogManager.getLogger(AuthHelper.class);

    /**
     * Retrieves the authenticated user from the session.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @return the authenticated user, or null if not logged in
     * @throws IOException if an input or output error occurs
     */
    public static User getLoggedInUser(HttpServletRequest req,
                                       HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            logger.warn("Unauthenticated user attempted to access a protected page");
            resp.sendRedirect("index.jsp");
            return null;
        }

        return (User) session.getAttribute("user");
    }

    /**
     * Retrieves yarn and verifies that it belongs
     * to the logged-in user.
     *
     * @param req the HTTP request containing the yarn ID
     * @param resp the HTTP response
     * @return the authorized yarn, or null if verification fails
     * @throws IOException if an input or output error occurs
     */
    public static Yarn getUserYarn(HttpServletRequest req,
                                   HttpServletResponse resp)
            throws IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return null;
        }

        int yarnId;

        try {
            yarnId = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid yarn ID provided");
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return null;
        }

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        Yarn yarn = yarnDao.getById(yarnId);

        if (yarn == null) {
            logger.warn("Yarn ID {} was not found", yarnId);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }

        if (yarn.getUser() == null ||
                yarn.getUser().getId() != user.getId()) {
            logger.warn("User ID {} attempted to access unauthorized yarn ID {}",
                    user.getId(), yarnId);
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return null;
        }

        return yarn;
    }

    /**
     * Retrieves a project and verifies that it belongs
     * to the logged-in user.
     *
     * @param req the HTTP request containing the project ID
     * @param resp the HTTP response
     * @return the authorized project, or null if verification fails
     * @throws IOException if an input or output error occurs
     */
    public static Project getUserProject(HttpServletRequest req,
                                         HttpServletResponse resp)
            throws IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return null;
        }

        int projectId;

        try {
            projectId = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid project ID provided");
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return null;
        }

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        Project project = projectDao.getById(projectId);

        if (project == null || project.getUser() == null ||
                project.getUser().getId() != user.getId()) {
            logger.warn("User ID {} attempted to access unavailable or unauthorized project ID {}",
                    user.getId(), projectId);
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return null;
        }

        return project;
    }
}