package controller;

import entity.User;
import entity.Yarn;
import persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@WebServlet(urlPatterns = {"/viewYarn"})
public class ViewYarn extends HttpServlet {
    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Retrieves the authenticated user's yarn inventory and forwards
     * the results to the yarn inventory JSP.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        String userName = (String) req.getSession().getAttribute("userName");

        if (userName == null) {
            logger.warn("Unauthenticated user attempted to access yarn inventory");
            resp.sendRedirect("index.jsp");
            return;
        }

        GenericDao<User> userDao = new GenericDao<>(User.class);
        List<User> users = userDao.findByPropertyEqual("userName", userName);

        if (users.size() != 1) {
            logger.warn("Unable to identify a unique user in the database");
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        User user = users.get(0);

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        List<Yarn> yarns = yarnDao.findByPropertyEqual("user", user);

        req.setAttribute("yarns", yarns);

        req.getRequestDispatcher("/viewYarn.jsp").forward(req, resp);

    }
}