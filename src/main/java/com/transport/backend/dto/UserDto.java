
package com.transport.backend.dto;

import com.transport.backend.enums.Role;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 *
 * @author ANTONIO
 */
@Data
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    
    private Long id;
    private String firebaseUid;
    private String name;
    private String email;
    private String phone;
    private Role role;
    private LocalDateTime createdAt;
}
