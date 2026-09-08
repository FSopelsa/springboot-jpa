package se.lexicon.g62_springboot.repo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import se.lexicon.g62_springboot.entity.User;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void derivedAndCustomQueriesReturnUsers() {
        User alice = userRepository.saveAndFlush(
                new User(null, "alice@example.com", "Alice Andersson", null));
        userRepository.saveAndFlush(
                new User(null, "bob@example.com", "Bob Berg", null));

        assertNotNull(alice.getCreateDate());
        assertEquals("Alice Andersson", userRepository.findByEmail("alice@example.com")
                .orElseThrow()
                .getFullName());
        assertEquals(1, userRepository.findByFullNameContaining("Andersson").size());
        assertEquals(1, userRepository.selectByFullNameContaining("Andersson").size());
        assertTrue(userRepository.findByCreateDateAfter(Instant.now().minusSeconds(5)).size() >= 2);
        assertTrue(userRepository.selectByCreateDateAfter(Instant.now().minusSeconds(5)).size() >= 2);
        assertTrue(userRepository.existsByEmail("bob@example.com"));
        assertFalse(userRepository.existsByEmail("missing@example.com"));
    }

    @Test
    void bulkUpdateChangesTheStoredUserName() {
        userRepository.saveAndFlush(
                new User(null, "alice@example.com", "Alice Andersson", null));

        assertEquals(1, userRepository.updateFullNameByEmail(
                "Alice Updated", "alice@example.com"));
        assertEquals("Alice Updated", userRepository.findByEmail("alice@example.com")
                .orElseThrow()
                .getFullName());
    }
}
