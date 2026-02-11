package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.UserRole;

@Data
@AllArgsConstructor
public class UserDtoRq {
    private String name;
    private String email;
    private UserRole role;
}
