package controller;

import entity.User;
import entity.Yarn;
import org.json.JSONArray;
import org.json.JSONObject;
import persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * REST resource for retrieving yarn inventory information.
 * Provides endpoints for retrieving all yarn belonging to
 * the authenticated user or an individual yarn by ID.
 *
 * @author Katie Schmidt
 */
@Path("/yarn")
public class yarnResource {

    private final GenericDao<Yarn> yarnDao = new GenericDao<>(Yarn.class);
    private final Logger logger = LogManager.getLogger(this.getClass());

    @Context
    private HttpServletRequest request;

    /**
     * Retrieves all yarn belonging to the authenticated user
     * and returns the inventory as a JSON array.
     *
     * @return HTTP response containing yarn inventory or an error status
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllYarn() {

        User user = getLoggedInUser();

        if (user == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }

        try {
            List<Yarn> yarns = yarnDao.findByPropertyEqual("user", user);
            JSONArray jsonArray = new JSONArray();

            for (Yarn yarn : yarns) {
                jsonArray.put(createYarnJson(yarn));
            }

            logger.debug("Retrieved {} yarn records for user ID {}",
                    yarns.size(), user.getId());

            return Response.ok(jsonArray.toString()).build();

        } catch (Exception e) {
            logger.error("Error retrieving yarn inventory", e);

            return Response.status(
                    Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Retrieves an individual yarn record by ID after verifying
     * that it belongs to the authenticated user.
     *
     * @param id the ID of the requested yarn
     * @return HTTP response containing yarn information or an error status
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getYarnById(@PathParam("id") int id) {

        User user = getLoggedInUser();

        if (user == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }

        if (id <= 0) {
            logger.warn("Invalid yarn ID requested: {}", id);
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        try {
            Yarn yarn = yarnDao.getById(id);

            if (yarn == null || yarn.getUser().getId() != user.getId()) {
                logger.warn("User ID {} requested unavailable yarn ID {}",
                        user.getId(), id);

                return Response.status(Response.Status.NOT_FOUND).build();
            }

            logger.debug("Retrieved yarn ID {} for user ID {}",
                    id, user.getId());

            return Response.ok(createYarnJson(yarn).toString()).build();

        } catch (Exception e) {
            logger.error("Error retrieving yarn ID {}", id, e);

            return Response.status(
                    Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Converts a yarn entity into a JSON object containing
     * its inventory information.
     *
     * @param yarn the yarn entity to convert
     * @return JSON object containing yarn information
     */
    private JSONObject createYarnJson(Yarn yarn) {

        // https://stleary.github.io/JSON-java/org/json/JSONObject.html
        // https://stleary.github.io/JSON-java/org/json/JSONArray.html

        JSONObject json = new JSONObject();

        json.put("id", yarn.getId());
        json.put("brandName", yarn.getBrandName());
        json.put("color", yarn.getColor());
        json.put("yarn amount", yarn.getYarnAmount());
        json.put("yarn size", yarn.getYarnSize());
        json.put("hook size", yarn.getHookSize());
        json.put("bought from", yarn.getBoughtFrom());

        return json;
    }

    /**
     * Retrieves the authenticated user using the user ID
     * stored in the current HTTP session.
     *
     * @return the authenticated user or null if authentication fails
     */
    private User getLoggedInUser() {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            logger.warn("Unauthenticated request to yarn API");
            return null;
        }

        int userId = (int) session.getAttribute("userId");

        GenericDao<User> userDao = new GenericDao<>(User.class);
        User user = userDao.getById(userId);

        if (user == null) {
            logger.warn("API request from unavailable user ID {}", userId);
        }

        return user;
    }
}