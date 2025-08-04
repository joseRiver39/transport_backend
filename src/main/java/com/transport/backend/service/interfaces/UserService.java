
package com.transport.backend.service.interfaces;

import com.transport.backend.dto.UserDto;
import java.util.Optional;

/**
 *
 * @author ANTONIO
 */
public interface UserService {
    
   public UserDto createdUser(UserDto userDto);
   
   public Optional<UserDto> getByFirebaseUid(String firebaseUid);
}
