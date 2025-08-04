
package com.transport.backend.repository;

import com.transport.backend.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author ANTONIO
 */
public interface UserRepository extends JpaRepository<User,Long> {
    
    Optional<User> findByFirebaseUid(String firebaseUid);
}
