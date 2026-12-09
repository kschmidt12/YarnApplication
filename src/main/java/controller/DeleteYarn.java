package controller;

import entity.Yarn;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import util.AuthHelper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
     * @param req  the HTTP request containing the yarn ID
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Yarn yarn = AuthHelper.getUserYarn(req, resp);

        if (yarn == null) {
            return;
        }

        GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
        yarnDao.delete(yarn);

        logger.info("Yarn ID {} deleted by user ID {}",
                yarn.getId(), yarn.getUser().getId());

        resp.sendRedirect("viewYarn");
    }
}