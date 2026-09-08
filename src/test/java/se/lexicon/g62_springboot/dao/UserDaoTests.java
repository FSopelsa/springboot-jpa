package se.lexicon.g62_springboot.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import se.lexicon.g62_springboot.entity.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@ActiveProfiles("test")
@Import(UserDaoImpl.class)
class UserDaoTests {

    @Autowired
    private UserDao userDao;

    @Test
    void entityManagerDaoCanSaveQueryAndUpdateUsers() {
        userDao.save(new User(null, "dao@example.com", "DAO Example", null));

        assertTrue(userDao.findByEmail("dao@example.com").isPresent());
        assertEquals(1, userDao.findByFullNameContaining("DAO").size());
        assertEquals(1, userDao.updateFullNameByEmail(
                "DAO Updated", "dao@example.com"));
        assertEquals("DAO Updated", userDao.findByEmail("dao@example.com")
                .orElseThrow()
                .getFullName());
    }
}
