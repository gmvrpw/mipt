package pw.gmvr.controller;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pw.gmvr.database.User;
import pw.gmvr.request.UsersRequestV1;
import pw.gmvr.request.UsersRequestV2;
import pw.gmvr.responce.UsersResponseV1;
import pw.gmvr.responce.UsersResponseV2;
import pw.gmvr.responce.UsersResponseV3;
import pw.gmvr.service.UserService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/v1/users")
    public UsersResponseV1 getUsersV1(UsersRequestV1 usersRequest) {
        ArrayList<User> users = userService.getUsersByLikeStringOrAll(usersRequest.getLogin());

        List<String> usersLogins = users.stream().map(User::getLogin).toList();

        return new UsersResponseV1(usersLogins);
    }

    @GetMapping("/v2/users")
    public UsersResponseV2 getUsersV2(UsersRequestV1 usersRequest) {
        ArrayList<User> users = userService.getUsersByLikeStringOrAll(usersRequest.getLogin());

        List<String> usersLogins = users.stream().map(User::getLogin).toList();
        Long countOfUsers = userService.getCountOfUsers();

        return new UsersResponseV2(usersLogins, countOfUsers);
    }

    @GetMapping("/v3/users")
    public UsersResponseV3 getUsersV3(UsersRequestV1 usersRequest) {
        ArrayList<User> users = userService.getUsersByLikeStringOrAll(usersRequest.getLogin());

        List<String> usersLogins = users.stream().map(User::getLogin).toList();
        List<UsersResponseV3.User> usersResponse = users.stream().map((
                user -> new UsersResponseV3.User(user.getLogin(), user.getName(), user.getLastName(),  user.getMiddleName()))
        ).toList();
        Long countOfUsers = userService.getCountOfUsers();

        return new UsersResponseV3(usersLogins, usersResponse, countOfUsers);
    }

    @GetMapping("/v4/users")
    public UsersResponseV3 getUsersV4(UsersRequestV2 usersRequest) {
        ArrayList<User> users;
        if (usersRequest.loginV2() == null) {
            users = userService.getUsersByLikeStringOrAll(usersRequest.login());
        } else {
            users = userService.getUserByRegExpAndLastNameAndAgeOrAll(usersRequest.loginV2(), null, null, null);
        }

        List<String> usersLogins = users.stream().map(User::getLogin).toList();
        List<UsersResponseV3.User> usersResponse = users.stream().map((
                user -> new UsersResponseV3.User(user.getLogin(), user.getName(), user.getLastName(),  user.getMiddleName()))
        ).toList();
        Long countOfUsers = userService.getCountOfUsers();

        return new UsersResponseV3(usersLogins, usersResponse, countOfUsers);
    }

    @GetMapping("/v5/users")
    public UsersResponseV3 getUsersV5(UsersRequestV2 usersRequest) {
        ArrayList<User> users;
        boolean allV2ArgsIsNull = ObjectUtils.allNull(usersRequest.loginV2(), usersRequest.lastName(), usersRequest.ageStarts(), usersRequest.ageEnds());
        if (usersRequest.login() != null && allV2ArgsIsNull) {
            users = userService.getUsersByLikeStringOrAll(usersRequest.login());
        } else {
            users = userService.getUserByRegExpAndLastNameAndAgeOrAll(
                    usersRequest.loginV2(),
                    usersRequest.lastName(),
                    usersRequest.ageStarts(),
                    usersRequest.ageEnds()
            );
        }

        List<String> usersLogins = users.stream().map(User::getLogin).toList();
        List<UsersResponseV3.User> usersResponse = users.stream().map((
                user -> new UsersResponseV3.User(user.getLogin(), user.getName(), user.getLastName(),  user.getMiddleName()))
        ).toList();
        Long countOfUsers = userService.getCountOfUsers();

        return new UsersResponseV3(usersLogins, usersResponse, countOfUsers);
    }
}
