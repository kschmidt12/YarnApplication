package controller;

import entity.Yarn;
import util.AuthHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import persistence.GenericDao;
import util.YarnValidator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles editing existing yarn records.
 * Verifies user ownership and validates submitted yarn
 * information before updating the database.
 *
 * @author Katie Schmidt
 */
@WebServlet(urlPatterns = {"/editYarn"})
public class EditYarn extends HttpServlet {
    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Retrieves the existing yarn and displays the edit form
     * after verifying user authorization.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Yarn yarn = AuthHelper.getUserYarn(req, resp);

        if (yarn == null) {
            return;
        }

        req.setAttribute("yarn", yarn);
        req.getRequestDispatcher("/editYarn.jsp").forward(req, resp);
    }

    /**
     * Validates submitted yarn information and updates an
     * existing yarn record belonging to the logged-in user.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Yarn yarn = AuthHelper.getUserYarn(req, resp);

        if (yarn == null) {
            return;
        }

        String brandName = req.getParameter("brandName");
        String color = req.getParameter("color");
        int yarnAmount = Integer.parseInt(req.getParameter("yarnAmount"));
        String yarnSize = req.getParameter("yarnSize");
        String hookSize = req.getParameter("hookSize");
        String boughtFrom = req.getParameter("boughtFrom");

        if (!YarnValidator.validateYarn(brandName, color,
                String.valueOf(yarnAmount), yarnSize, hookSize, boughtFrom, resp)) {
            return;
        }

        yarn.setBrandName(brandName);
        yarn.setColor(color);
        yarn.setYarnAmount(String.valueOf(yarnAmount));
        yarn.setYarnSize(yarnSize);
        yarn.setHookSize(hookSize);
        yarn.setBoughtFrom(boughtFrom);

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        yarnDao.update(yarn);
        logger.debug("Successfully updated yarn ID {}", yarn.getId());
        resp.sendRedirect("viewYarn");
    }
}