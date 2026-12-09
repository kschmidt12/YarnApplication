package util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Set;

/**
 * Validates yarn information submitted through
 * the add and edit yarn forms.
 *
 * @author Katie Schmidt
 */
public class YarnValidator {

    private static final Logger logger =
            LogManager.getLogger(YarnValidator.class);

    /**
     * Validates submitted yarn information.
     *
     * @param brandName the yarn brand
     * @param color the yarn color
     * @param yarnAmount the amount of yarn
     * @param yarnSize the yarn weight
     * @param hookSize the recommended hook size
     * @param boughtFrom the purchase location
     * @param resp the HTTP response
     * @return true if valid, false otherwise
     * @throws IOException if an input or output error occurs
     */
    public static boolean validateYarn(
            String brandName, String color, String yarnAmount,
            String yarnSize, String hookSize, String boughtFrom,
            HttpServletResponse resp) throws IOException {

        // Validate required fields
        if (brandName == null || brandName.isBlank() ||
                color == null || color.isBlank() ||
                hookSize == null || hookSize.isBlank() ||
                boughtFrom == null || boughtFrom.isBlank()) {

            logger.warn("Missing required yarn information");

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "All yarn fields are required");
            return false;
        }

        // Validate yarn amount
        try {
            int amount = Integer.parseInt(yarnAmount);

            if (amount < 1) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Yarn amount must be at least 1");
                return false;
            }

        } catch (NumberFormatException e) {
            logger.warn("Invalid yarn amount submitted");

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Yarn amount must be a whole number");
            return false;
        }

        // Validate yarn weight
        Set<String> validWeights = Set.of(
                "0 - Lace",
                "1 - Super Fine",
                "2 - Fine",
                "3 - Light",
                "4 - Medium(Worsted)",
                "5 - Bulky",
                "6 - Super Bulky",
                "7 - Jumbo"
        );

        if (yarnSize == null || !validWeights.contains(yarnSize)) {
            logger.warn("Invalid yarn weight submitted");

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid yarn weight");
            return false;
        }

        return true;
    }
}