package persistence;

import entity.User;
import entity.Yarn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserDaoTest {

    GenericDao<Yarn> yarnDao;
    GenericDao<User> userDao;


    @BeforeEach
    void setUp() {

        Database database = Database.getInstance();
        database.runSQL("clean.sql");
        yarnDao = new GenericDao<>(Yarn.class);
        userDao = new GenericDao<>(User.class);
    }

    @Test
    void getAllUsers() {
        List<User> users = userDao.getAll();
        assertEquals(2, users.size());
    }

    @Test
    void getByIdUser() {
        User retrievedUser = userDao.getById(1);
        assertEquals("Katie Schmidt", retrievedUser.getName());
    }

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

    @Test
    void updateUser() {
        User retrievedUser = userDao.getById(1);
        retrievedUser.setUserName("changedUsername");
        userDao.update(retrievedUser);
        User changedUser = userDao.getById(1);
        assertEquals("changedUsername", changedUser.getUserName());
    }

    @Test
    void findByPropertyEqualUser() {
        List<User> user = userDao.findByPropertyEqual("name", "Katie Schmidt");
        assertEquals(1, user.size());
        assertEquals(1, user.get(0).getId());
    }

    @Test
    void testFindByPropertyEqualUser() {
        List<User> user = userDao.findByPropertyEqual("name", "Katie Schmidt");
        assertEquals(1, user.size());
        assertEquals(1, user.get(0).getId());
    }
}

