package controller;

import entity.User;
import entity.Yarn;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles adding yarn to the logged-in user's stash.
 * Verifies authentication and validates submitted yarn
 * information before saving it to the database.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/addYarn"})
public class AddYarn extends HttpServlet {
    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the add yarn form for an authenticated user.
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
            logger.warn("Unauthenticated user attempted to access add yarn");
            resp.sendRedirect("index.jsp");
            return;
        }

        req.getRequestDispatcher("/addYarn.jsp").forward(req, resp);
    }

    /**
     * Validates submitted yarn information and saves a new
     * yarn record associated with the logged-in user.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            logger.warn("Unauthenticated user attempted to access add yarn");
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

        String brandName = req.getParameter("brandName");
        String color = req.getParameter("color");
        String yarnAmount = req.getParameter("yarnAmount");
        String yarnSize = req.getParameter("yarnSize");
        String hookSize = req.getParameter("hookSize");
        String boughtFrom = req.getParameter("boughtFrom");

        Yarn yarn = new Yarn();

        yarn.setBrandName(brandName);
        yarn.setColor(color);
        yarn.setYarnAmount(yarnAmount);
        yarn.setYarnSize(yarnSize);
        yarn.setHookSize(hookSize);
        yarn.setBoughtFrom(boughtFrom);

        yarn.setUser(user);

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        yarnDao.insert(yarn);

        resp.sendRedirect("viewYarn");
    }
}