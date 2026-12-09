package persistence;

import entity.User;
import entity.Yarn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests database operations for the Yarn entity using GenericDao.
 * Verifies CRUD operations, property searches, and the
 * relationship between yarn and its associated user.
 *
 * @author Katie Schmidt
 */
class YarnDaoTest {

    GenericDao<Yarn> yarnDao;
    GenericDao<User> userDao;

    /**
     * Resets the test database and initializes the DAOs
     * before each test to ensure consistent test data.
     */
    @BeforeEach
    void setUp() {

        Database database = Database.getInstance();
        database.runSQL("clean.sql");
        yarnDao = new GenericDao<>(Yarn.class);
        userDao = new GenericDao<>(User.class);
    }

    /**
     * Verifies that all yarn records are retrieved from the database.
     */
    @Test
    void getAllYarn() {
        List<Yarn> yarns = yarnDao.getAll();
        assertEquals(2, yarns.size());
    }

    /**
     * Verifies that yarn can be retrieved by its ID
     * and contains the expected brand name.
     */
    @Test
    void getByIdYarn() {
        Yarn retrievedYarn = yarnDao.getById(1);
        assertEquals("Lions Brand", retrievedYarn.getBrandName());
    }

    /**
     * Verifies that a yarn record can be deleted without
     * deleting its associated user.
     */
    @Test
    void deleteYarn() {
        Yarn retrievedYarn = yarnDao.getById(1);

        yarnDao.delete(retrievedYarn);

        Yarn deletedYarn = yarnDao.getById(retrievedYarn.getId());
        assertNull(deletedYarn);

        assertNotNull(userDao.getById(1));
    }

    /**
     * Verifies that a new yarn record can be inserted
     * and correctly associated with an existing user.
     */
    @Test
    void insertYarn() {
        User user = userDao.getById(1);
        Yarn yarn = new Yarn();
        yarn.setBrandName("I Love This Yarn");
        yarn.setColor("pink");
        yarn.setYarnAmount("4");
        yarn.setYarnSize("3");
        yarn.setHookSize("5 to 6");
        yarn.setBoughtFrom("Hobby Lobby");
        yarn.setUser(user);
        yarnDao.insert(yarn);

        Yarn newYarn = yarnDao.getById(yarn.getId());

        assertEquals("I Love This Yarn", newYarn.getBrandName());

        assertEquals(user.getId(), newYarn.getUser().getId());
    }

    /**
     * Verifies that changes to an existing yarn's color
     * are successfully saved to the database.
     */
    @Test
    void updateYarn() {
        Yarn retrievedYarn = yarnDao.getById(1);
        retrievedYarn.setColor("green");
        yarnDao.update(retrievedYarn);
        Yarn changedYarn = yarnDao.getById(1);
        assertEquals("green", changedYarn.getColor());
    }

    /**
     * Verifies that yarn can be retrieved by searching
     * for a matching color.
     */
    @Test
    void findByPropertyEqualYarn() {
        List<Yarn> yarn = yarnDao.findByPropertyEqual("color", "purple");
        assertEquals(1, yarn.size());
        assertEquals(1, yarn.get(0).getId());
    }


}