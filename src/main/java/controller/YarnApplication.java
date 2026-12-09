package controller;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

/**
 * Configures the REST application and registers the yarn
 * resource for API endpoints.
 *
 * @author Katie Schmidt
 */
@ApplicationPath("/api")
public class YarnApplication extends Application {

    /**
     * Registers the resource classes used by the REST application.
     *
     * @return the set of registered REST resource classes
     */
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(YarnResource.class);
        return classes;
    }
}