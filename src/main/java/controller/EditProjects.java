package controller;

import entity.Project;
import entity.Yarn;
import entity.User;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Handles editing existing projects belonging to the logged-in user.
 * Verifies project and yarn ownership before updating project
 * information and associated yarn.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/editProjects"})
public class EditProjects extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the edit project form with existing project information,
     * available yarn, and previously selected yarn.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Project project = getUserProject(req, resp);

        if (project == null) {
            return;
        }

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);

        List<Yarn> yarns = yarnDao.findByPropertyEqual(
                "user", project.getUser());

        Set<Integer> selectedYarnIds = new HashSet<>();

        for (Yarn yarn : project.getYarns()) {
            selectedYarnIds.add(yarn.getId());
        }

        req.setAttribute("project", project);
        req.setAttribute("yarns", yarns);
        req.setAttribute("selectedYarnIds", selectedYarnIds);

        logger.debug("Displaying edit form for project ID {}",
                project.getId());

        req.getRequestDispatcher("/editProjects.jsp").forward(req, resp);
    }

    /**
     * Validates submitted project information and updates the project
     * and its associated yarn after verifying user ownership.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Project project = getUserProject(req, resp);

        if (project == null) {
            return;
        }

        String projectName = req.getParameter("project");
        String projectDescription = req.getParameter("projectDescription");
        String progress = req.getParameter("progress");
        String patternUrl = req.getParameter("patternUrl");

        // Validate project name
        if (projectName == null || projectName.isBlank()) {
            logger.warn("Missing project name for project ID {}",
                    project.getId());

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

                logger.warn("Invalid pattern URL submitted for project ID {}",
                        project.getId());

                resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid pattern URL");
                return;
            }
        } else {
            patternUrl = null;
        }

        // Retrieve selected yarn IDs
        String[] yarnIds = req.getParameterValues("yarnIds");

        Set<Yarn> selectedYarns = new HashSet<>();
        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);

        if (yarnIds != null) {
            for (String id : yarnIds) {

                int yarnId;

                try {
                    yarnId = Integer.parseInt(id);
                } catch (NumberFormatException e) {
                    logger.warn("Invalid yarn ID submitted for project ID {}",
                            project.getId());

                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                Yarn yarn = yarnDao.getById(yarnId);

                // Verify yarn belongs to the logged-in user
                if (yarn == null || yarn.getUser().getId()
                        != project.getUser().getId()) {

                    logger.warn("User ID {} attempted to associate unavailable yarn ID {}",
                            project.getUser().getId(), yarnId);

                    resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                selectedYarns.add(yarn);
            }
        }

        // Update project after validation is complete
        project.setProject(projectName);
        project.setProjectDescription(projectDescription);
        project.setProgress(progress);
        project.setPatternUrl(patternUrl);
        project.setYarns(selectedYarns);

        // Save changes to the database
        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        projectDao.update(project);

        logger.info("Project ID {} updated by user ID {}",
                project.getId(), project.getUser().getId());

        resp.sendRedirect("viewProject");
    }

    /**
     * Retrieves a project and verifies that it belongs to
     * the logged-in user.
     *
     * @param req the HTTP request containing the project ID
     * @param resp the HTTP response
     * @return the authorized project, or null if authentication,
     *         validation, or authorization fails
     * @throws IOException if an input or output error occurs
     */
    private Project getUserProject(HttpServletRequest req,
                                   HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            logger.warn("Unauthenticated user attempted to edit a project");

            resp.sendRedirect("index.jsp");
            return null;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        int projectId;

        try {
            projectId = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid project ID submitted by user ID {}", userId);

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return null;
        }

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        Project project = projectDao.getById(projectId);

        // Verify project belongs to the logged-in user
        if (project == null || project.getUser().getId() != userId) {
            logger.warn("User ID {} attempted to access unavailable project ID {}",
                    userId, projectId);

            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return null;
        }

        return project;
    }
}