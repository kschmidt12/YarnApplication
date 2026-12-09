package persistence;

import entity.User;
import entity.Yarn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests database operations for the User entity using GenericDao.
 * Verifies CRUD operations, property searches, and cascading
 * deletion of associated yarn records.
 *
 * @author Katie Schmidt
 */
public class UserDaoTest {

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
     * Verifies that all users are retrieved from the database.
     */
    @Test
    void getAllUsers() {
        List<User> users = userDao.getAll();
        assertEquals(2, users.size());
    }

    /**
     * Verifies that a user can be retrieved by their ID
     * and contains the expected name.
     */
    @Test
    void getByIdUser() {
        User retrievedUser = userDao.getById(1);
        assertEquals("Katie Schmidt", retrievedUser.getName());
    }


    /**
     * Verifies that a user can be deleted and that associated
     * yarn records are also removed from the database.
     */
    @Test
    void deleteUser() {

        User retrievedUser = userDao.getById(1);
        Yarn retrievedYarn = yarnDao.getById(2);

        assertEquals(retrievedUser.getId(), retrievedYarn.getUser().getId());

        userDao.delete(retrievedUser);
        User deletedUser = userDao.getById(retrievedUser.getId());
        assertNull(deletedUser);

        Yarn yarnDeleted = yarnDao.getById(2);
        assertNull(yarnDeleted);
    }

    /**
     * Verifies that a new user can be inserted into the
     * database and successfully retrieved.
     */
    @Test
    void insertUser() {
        User user = new User();
        user.setName("Harper Schmidt");
        user.setEmail("harper@gmail.com");
        user.setUserName("HarperSchmidt");
        userDao.insert(user);

        User newUser = userDao.getById(user.getId());

        assertEquals("Harper Schmidt", newUser.getName());
    }

    /**
     * Verifies that changes to an existing user's username
     * are successfully saved to the database.
     */
    @Test
    void updateUser() {
        User retrievedUser = userDao.getById(1);
        retrievedUser.setUserName("changedUsername");
        userDao.update(retrievedUser);
        User changedUser = userDao.getById(1);
        assertEquals("changedUsername", changedUser.getUserName());
    }

    /**
     * Verifies that a user can be retrieved by searching
     * for a matching name.
     */
    @Test
    void findByPropertyEqualUser() {
        List<User> user = userDao.findByPropertyEqual("name", "Katie Schmidt");
        assertEquals(1, user.size());
        assertEquals(1, user.get(0).getId());
    }

    /**
     * Verifies that a user can be retrieved by searching
     * for a matching name.
     */
    @Test
    void testFindByPropertyEqualUser() {
        List<User> user = userDao.findByPropertyEqual("name", "Katie Schmidt");
        assertEquals(1, user.size());
        assertEquals(1, user.get(0).getId());
    }
}

