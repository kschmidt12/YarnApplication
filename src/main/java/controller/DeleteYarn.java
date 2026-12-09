package controller;

import entity.Yarn;
import entity.User;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles deleting yarn from the logged-in user's stash.
 * Verifies authentication and yarn ownership before deletion.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/deleteYarn"})
public class DeleteYarn extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Deletes an existing yarn record after validating the yarn ID
     * and verifying that it belongs to the logged-in user.
     *
     * @param req the HTTP request containing the yarn ID
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            logger.warn("Unauthenticated user attempted to delete yarn");
            resp.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        int userId = user.getId();

        int yarnId;

        try {
            yarnId = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            logger.warn("Invalid yarn ID submitted by user ID {}", user.getId());
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        Yarn yarn = yarnDao.getById(yarnId);

        if (yarn == null) {
            logger.warn("Yarn ID {} was not found", yarnId);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        if (yarn.getUser().getId() != userId) {
            logger.warn("User ID {} attempted to delete unauthorized yarn ID {}",
                    userId, yarnId);
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        yarnDao.delete(yarn);

        logger.info("Yarn ID {} deleted by user ID {}", yarnId, userId);

        resp.sendRedirect("viewYarn");
    }
}