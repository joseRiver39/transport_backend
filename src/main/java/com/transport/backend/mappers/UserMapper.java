
package com.transport.backend.mappers;

import com.transport.backend.dto.UserDto;
import com.transport.backend.entity.User;
import org.mapstruct.Mapper;

/**
 *
 * @author ANTONIO
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserDto toDto(User user);
    
    User toEntity(UserDto userDto);
}
