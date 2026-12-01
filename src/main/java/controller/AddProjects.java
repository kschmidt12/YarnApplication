package controller;

import entity.Project;
import entity.User;
import entity.Yarn;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * Handles adding projects for the logged-in user.
 * Supports manually entered projects and projects populated
 * from external API search results. Verifies yarn ownership
 * before associating yarn with a project.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/addProjects"})
public class AddProjects extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the add project form and retrieves the user's
     * available yarn. Populates project information from API
     * search results when provided.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return;
        }

        // Retrieve the user's yarn stash
        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        List<Yarn> yarns = yarnDao.findByPropertyEqual("user", user);

        logger.debug("Retrieved {} yarn records for user ID {}",
                yarns.size(), user.getId());

        req.setAttribute("yarns", yarns);

        // Retrieve information passed from API search results
        req.setAttribute("projectName", req.getParameter("project"));
        req.setAttribute("projectDescription",
                req.getParameter("projectDescription"));
        req.setAttribute("patternUrl", req.getParameter("patternUrl"));
        req.setAttribute("selectedYarnId", req.getParameter("yarnId"));

        req.getRequestDispatcher("/addProjects.jsp").forward(req, resp);
    }

    /**
     * Validates submitted project information and saves a new
     * project with its associated yarn. Verifies that all selected
     * yarn belongs to the logged-in user before saving.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return;
        }

        String projectName = req.getParameter("project");
        String projectDescription = req.getParameter("projectDescription");
        String progress = req.getParameter("progress");
        String patternUrl = req.getParameter("patternUrl");

        // Validate project name
        if (projectName == null || projectName.isBlank()) {
            logger.warn("Missing project name submitted by user ID {}",
                    user.getId());

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Project name is required");
            return;
        }

        projectName = projectName.trim();

        // Validate pattern URL
        if (patternUrl != null && !patternUrl.isBlank()) {
            patternUrl = patternUrl.trim();

            if (patternUrl.length() > 2048 ||
                    !(patternUrl.startsWith("https://") ||
                            patternUrl.startsWith("http://"))) {

                logger.warn("Invalid pattern URL submitted by user ID {}",
                        user.getId());

                resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid pattern URL");
                return;
            }
        } else {
            patternUrl = null;
        }

        Project project = new Project();

        project.setProject(projectName);
        project.setProjectDescription(projectDescription);
        project.setProgress(progress);
        project.setPatternUrl(patternUrl);
        project.setUser(user);

        String[] yarnIds = req.getParameterValues("yarnIds");

        Set<Yarn> selectedYarns = new HashSet<>();
        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);

        if (yarnIds != null) {
            for (String id : yarnIds) {

                int yarnId;

                try {
                    yarnId = Integer.parseInt(id);
                } catch (NumberFormatException e) {
                    logger.warn("Invalid yarn ID submitted by user ID {}",
                            user.getId());

                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                Yarn yarn = yarnDao.getById(yarnId);

                if (yarn == null || yarn.getUser().getId() != user.getId()) {
                    logger.warn("User ID {} attempted to associate unavailable yarn ID {}",
                            user.getId(), yarnId);

                    resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                selectedYarns.add(yarn);
            }
        }

        project.setYarns(selectedYarns);

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        projectDao.insert(project);

        logger.info("Project created by user ID {} with {} associated yarn records",
                user.getId(), selectedYarns.size());

        resp.sendRedirect("viewProject");
    }

    /**
     * Retrieves the currently logged-in user from the database
     * using the user ID stored in the session.
     *
     * @param req the HTTP request containing the user session
     * @param resp the HTTP response
     * @return the authenticated user, or null if authentication
     *         or user verification fails
     * @throws IOException if an input or output error occurs
     */
    private User getLoggedInUser(HttpServletRequest req,
                                 HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            logger.warn("Unauthenticated user attempted to access add projects");

            resp.sendRedirect("index.jsp");
            return null;
        }

        int userId = (int) session.getAttribute("userId");

        GenericDao<User> userDao = new GenericDao<>(User.class);
        User user = userDao.getById(userId);

        if (user == null) {
            logger.warn("User ID {} was not found in the database", userId);

            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return null;
        }

        return user;
    }
}