package controller;

import entity.User;
import entity.Yarn;
import entity.TavilyResponse;
import persistence.GenericDao;
import persistence.TavilyDao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Searches for crochet patterns based on the user's yarn.
 * Uses the Tavily API to retrieve patterns based on yarn weight
 * after verifying authentication and yarn ownership.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/findProjects"})
public class FindProjects extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the search form with the logged-in user's yarn stash.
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

        loadYarns(req, user);

        req.getRequestDispatcher("/findProjects.jsp").forward(req, resp);
    }

    /**
     * Searches for crochet patterns using the selected yarn weight.
     * Verifies yarn ownership before requesting results from the
     * Tavily API and displaying them to the user.
     *
     * @param req the HTTP request containing the selected yarn ID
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

        loadYarns(req, user);

        int yarnId;

        try {
            yarnId = Integer.parseInt(req.getParameter("yarnId"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid yarn ID submitted by user ID {}",
                    user.getId());

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        Yarn yarn = yarnDao.getById(yarnId);

        // Verify yarn belongs to the logged-in user
        if (yarn == null || yarn.getUser().getId() != user.getId()) {
            logger.warn("User ID {} attempted to search using unavailable yarn ID {}",
                    user.getId(), yarnId);

            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        req.setAttribute("selectedYarn", yarn);

        try {
            TavilyDao tavilyDao = new TavilyDao();

            logger.debug("Searching for crochet patterns using yarn ID {} and weight {}",
                    yarnId, yarn.getYarnSize());

            TavilyResponse response =
                    tavilyDao.searchProjects(yarn.getYarnSize());

            req.setAttribute("results", response.getResults());

            logger.info("Crochet pattern search completed for user ID {}",
                    user.getId());

        } catch (Exception e) {
            logger.error("Error searching for crochet patterns for user ID {}",
                    user.getId(), e);

            req.setAttribute("error",
                    "Unable to retrieve patterns. Please try again.");
        }

        req.getRequestDispatcher("/findProjects.jsp").forward(req, resp);
    }

    /**
     * Retrieves the logged-in user's yarn stash and makes
     * it available to the search form.
     *
     * @param req the HTTP request
     * @param user the authenticated user
     */
    private void loadYarns(HttpServletRequest req, User user) {

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        List<Yarn> yarns = yarnDao.findByPropertyEqual("user", user);

        logger.debug("Retrieved {} yarn records for user ID {}",
                yarns.size(), user.getId());

        req.setAttribute("yarns", yarns);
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
            logger.warn("Unauthenticated user attempted to search for patterns");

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