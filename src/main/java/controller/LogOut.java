package controller;

import util.PropertiesLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Logs the user out by invalidating their session
 * and redirecting to the AWS Cognito logout endpoint.
 */
@WebServlet(urlPatterns = {"/logOut"})
public class LogOut extends HttpServlet implements PropertiesLoader {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Ends the user's session and redirects to Cognito logout.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        logger.debug("User session invalidated");

        Properties properties = loadProperties("/cognito.properties");

        String clientId = properties.getProperty("client.id");
        String logoutUrl = properties.getProperty("logoutURL");
        String logoutRedirect = properties.getProperty("logoutRedirectURL");

        String url = logoutUrl
                + "?client_id=" + clientId
                + "&logout_uri=" + URLEncoder.encode(
                logoutRedirect, StandardCharsets.UTF_8);

        resp.sendRedirect(url);
    }
}