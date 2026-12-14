package util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Set;

/**
 * Validates project information submitted through
 * the add and edit project forms.
 *
 * @author Katie Schmidt
 */
public class ProjectValidator {

    private static final Logger logger =
            LogManager.getLogger(ProjectValidator.class);

    /**
     * Validates submitted project information.
     *
     * @param projectName the project name
     * @param progress the current project status
     * @param patternUrl the optional pattern URL
     * @param resp the HTTP response
     * @return true if valid, false otherwise
     * @throws IOException if an input or output error occurs
     */
    public static boolean validateProject(
            String projectName, String progress,
            String patternUrl, HttpServletResponse resp)
            throws IOException {

        // Validate project name
        if (projectName == null || projectName.isBlank()) {
            logger.warn("Missing project name");

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Project name is required");
            return false;
        }

        // Validate project progress
        Set<String> validProgress = Set.of(
                "Not Started",
                "In Progress",
                "On Hold",
                "Completed"
        );

        if (progress == null || !validProgress.contains(progress)) {
            logger.warn("Invalid project progress submitted");

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid project progress");
            return false;
        }

        // Validate optional pattern URL
        if (patternUrl != null && !patternUrl.isBlank()) {
            String url = patternUrl.trim();

            if (url.length() > 2048 ||
                    !(url.startsWith("https://") ||
                            url.startsWith("http://"))) {

                logger.warn("Invalid pattern URL submitted");

                resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid pattern URL");
                return false;
            }
        }

        return true;
    }
}