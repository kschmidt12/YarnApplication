package persistence;

import entity.Project;
import entity.User;
import entity.Yarn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests database operations for the Project entity.
 *
 * @author Katie Schmidt
 */
public class ProjectDaoTest {

    GenericDao<Project> projectDao;
    GenericDao<User> userDao;
    GenericDao<Yarn> yarnDao;

    /**
     * Resets the database and initializes the DAOs
     * before each test.
     */
    @BeforeEach
    void setUp() {
        Database database = Database.getInstance();
        database.runSQL("clean.sql");

        projectDao = new GenericDao<>(Project.class);
        userDao = new GenericDao<>(User.class);
        yarnDao = new GenericDao<>(Yarn.class);
    }

    /**
     * Tests retrieving all projects from the database.
     */
    @Test
    void getAllProjects() {
        List<Project> projects = projectDao.getAll();
        assertEquals(2, projects.size());
    }

    /**
     * Tests retrieving a project by its ID.
     */
    @Test
    void getByIdProject() {
        Project retrievedProject = projectDao.getById(1);
        assertEquals("Winter Hat", retrievedProject.getProject());
    }

    /**
     * Tests deleting a project without deleting its
     * associated user or yarn.
     */
    @Test
    void deleteProject() {
        Project retrievedProject = projectDao.getById(1);

        projectDao.delete(retrievedProject);

        Project deletedProject = projectDao.getById(1);
        assertNull(deletedProject);

        assertNotNull(userDao.getById(1));
        assertNotNull(yarnDao.getById(1));
    }

    /**
     * Tests inserting a new project with an associated
     * user and yarn.
     */
    @Test
    void insertProject() {
        User user = userDao.getById(1);
        Yarn yarn = yarnDao.getById(1);

        Project project = new Project();
        project.setProject("Baby Blanket");
        project.setProjectDescription("Crochet baby blanket");
        project.setProgress("Not Started");
        project.setPatternUrl("https://example.com/pattern");
        project.setUser(user);

        Set<Yarn> yarns = new HashSet<>();
        yarns.add(yarn);
        project.setYarns(yarns);

        projectDao.insert(project);

        Project newProject = projectDao.getById(project.getId());

        assertEquals("Baby Blanket", newProject.getProject());
        assertEquals(user.getId(), newProject.getUser().getId());
        assertEquals(1, newProject.getYarns().size());
        assertEquals(yarn.getId(),
                newProject.getYarns().iterator().next().getId());
        assertEquals("https://example.com/pattern",
                newProject.getPatternUrl());
    }

    /**
     * Tests updating an existing project's progress.
     */
    @Test
    void updateProject() {
        Project retrievedProject = projectDao.getById(1);
        retrievedProject.setProgress("Completed");

        projectDao.update(retrievedProject);

        Project changedProject = projectDao.getById(1);
        assertEquals("Completed", changedProject.getProgress());
    }

    /**
     * Tests finding a project by its name.
     */
    @Test
    void findByPropertyEqualProject() {
        List<Project> projects =
                projectDao.findByPropertyEqual("project", "Winter Hat");

        assertEquals(1, projects.size());
        assertEquals(1, projects.get(0).getId());
    }

    /**
     * Tests retrieving the user and yarn associated
     * with a project.
     */
    @Test
    void getProjectRelationships() {
        Project project = projectDao.getById(1);

        assertEquals(1, project.getUser().getId());
        assertEquals(1, project.getYarns().size());
        assertEquals(1,
                project.getYarns().iterator().next().getId());
    }
}
