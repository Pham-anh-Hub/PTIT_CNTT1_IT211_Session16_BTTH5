package session16_btth5.ptit_cntt1_it211_session16_btth5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session16_btth5.ptit_cntt1_it211_session16_btth5.model.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findUserByUsername(String username);
}

