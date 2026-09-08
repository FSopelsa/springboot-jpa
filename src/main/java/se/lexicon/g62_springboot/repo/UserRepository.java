package se.lexicon.g62_springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import se.lexicon.g62_springboot.entity.User;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // SELECT * FROM user WHERE email = ?
    Optional<User> findByEmail(String email);

    // SELECT * FROM user WHERE full_name LIKE %?%
    List<User> findByFullNameContaining(String name);

    List<User> findByCreateDateAfter(Instant date);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.fullName LIKE %:name% ")
    List<User> selectByFullNameContaining(@Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.createDate > :date")
    List<User> selectByCreateDateAfter(@Param("date") Instant date);

	@Transactional
	@Modifying(clearAutomatically = true, flushAutomatically = true)
	@Query("UPDATE User u SET u.fullName = :name WHERE u.email = :email")
    int updateFullNameByEmail(@Param("name") String name, @Param("email")String email);

}
