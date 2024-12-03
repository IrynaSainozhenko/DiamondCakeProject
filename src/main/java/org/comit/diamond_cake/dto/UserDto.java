package org.comit.diamond_cake.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.comit.diamond_cake.entities.User;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 2024-11-30
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */




    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Schema(name = "User", description = "Данные пользователя")
    public class UserDto {

        @Schema(description = "идентификатор пользователя", example = "1")
        private Long id;

        @Schema(description = "имя пользователя", example = "Dmytro")
        private String firstName;

        @Schema(description = "фамилия пользователя", example = "Didenko")
        private String lastName;

        @Schema(description = "Email пользователя", example = "user@mail.com")
        private String email;

        @Schema(description = "Роль пользователя", example = "USER")
        private String role;

        public static UserDto from(User user) {
            return UserDto.builder()
                    .id(user.getId())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .email(user.getEmail())
                    .role(user.getRole().toString())
                    .build();
        }

        public static List<UserDto> from(Collection<User> users) {
            return users.stream()
                    .map(UserDto::from)
                    .collect(Collectors.toList());
        }
}
