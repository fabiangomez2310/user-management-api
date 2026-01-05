package com.fabian.user_management.dto;

import com.fabian.user_management.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    public User toEntity(){
        User user = new User();
        user.setName(this.name);
        user.setEmail(this.email);

        return user;
    }

}
