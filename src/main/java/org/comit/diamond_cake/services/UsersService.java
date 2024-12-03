package org.comit.diamond_cake.services;

import lombok.RequiredArgsConstructor;
import org.comit.diamond_cake.dto.NewUserDto;
import org.comit.diamond_cake.dto.UserDto;
import org.comit.diamond_cake.entities.User;
import org.comit.diamond_cake.exceptions.RestException;
import org.comit.diamond_cake.repositories.UsersRepository;
import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static org.comit.diamond_cake.dto.UserDto.from;

/**
 * 2024-11-30
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */
@RequiredArgsConstructor
@Service
public class UsersService {

    private final UsersRepository usersRepository;

    private final PasswordEncoder passwordEncoder;

    public UserDto register(NewUserDto newUser) {

        if (usersRepository.existsByEmail(newUser.getEmail())) {
            throw new RestException(HttpStatus.CONFLICT,
                    "User with email <" + newUser.getEmail() + "> already exists");
        }

        User user = User.builder()
                .email(newUser.getEmail())
                .hashPassword(passwordEncoder.encode(newUser.getPassword()))
                .role(User.Role.USER)
                .build();

        usersRepository.save(user);

        return from(user);
    }

    public UserDto getUserById(Long currentUserId) {
        return from(usersRepository.findById(currentUserId).orElseThrow());
    }
}