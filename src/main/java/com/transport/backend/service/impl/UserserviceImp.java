
package com.transport.backend.service.impl;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import com.transport.backend.dto.UserDto;
import com.transport.backend.entity.User;
import com.transport.backend.mappers.UserMapper;
import com.transport.backend.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.transport.backend.service.interfaces.UserService;

/**
 *
 * @author ANTONIO
 */
@Service
public class UserserviceImp implements UserService  {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserMapper UserMapper;

    @Override
    public UserDto createdUser(UserDto userDto) {
          
         // 1. Crear el usuario en Firebase
     // 1. Crear el usuario en Firebase
    UserRecord.CreateRequest request = new UserRecord.CreateRequest()
        .setEmail(userDto.getEmail())
        .setDisplayName(userDto.getName());

    try {
        UserRecord userRecord = FirebaseAuth.getInstance().createUser(request);
        userDto.setFirebaseUid(userRecord.getUid());
    } catch (FirebaseAuthException e) {
        throw new RuntimeException("Error al crear el usuario en Firebase: " + e.getMessage(), e);
    }
        
       User user   = UserMapper.toEntity(userDto);      
       User savedUser = userRepository.save(user);
       return UserMapper.toDto(savedUser);
    }

    @Override
    public Optional<UserDto> getByFirebaseUid(String firebaseUid) {
     
        return userRepository.findByFirebaseUid(firebaseUid)
                .map(UserMapper:: toDto);
              
    }
    
  
    
}
