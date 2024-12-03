package org.comit.diamond_cake.controllers;

import lombok.RequiredArgsConstructor;
import org.comit.diamond_cake.controllers.api.UsersApi;
import org.comit.diamond_cake.dto.NewUserDto;
import org.comit.diamond_cake.dto.UserDto;
import org.comit.diamond_cake.security.details.AuthenticatedUser;
import org.comit.diamond_cake.services.UsersService;
import org.springframework.web.bind.annotation.RestController;

/**
 * 2024-11-30
 * diamond-cake
 *
 * @author Iryna Sainozhenko
 */


@RequiredArgsConstructor
@RestController
public class UsersController implements UsersApi {

    private final UsersService usersService;

    @Override
    public UserDto register(NewUserDto newUser) {
        return usersService.register(newUser);
    }

    @Override
    public UserDto getProfile(AuthenticatedUser user) {
        Long currentUserId = user.getId();
        return usersService.getUserById(currentUserId);
    }
}
