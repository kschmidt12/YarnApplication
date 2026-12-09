package controller;

import entity.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Displays the dashboard for authenticated users.
 * Redirects unauthenticated users to the home page.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/dashboard"})
public class Dashboard extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Verifies authentication before displaying the dashboard.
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

        if (session == null || session.getAttribute("user") == null) {
            logger.warn("Unauthenticated user attempted to access dashboard");
            resp.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        logger.debug("Dashboard accessed by user ID {}", user.getId());

        req.getRequestDispatcher("/dashboard.jsp").forward(req, resp);
    }
}