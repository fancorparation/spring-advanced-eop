package fan.company.springadvancedeop.controller;

import fan.company.springadvancedeop.entity.Users;
import fan.company.springadvancedeop.payload.UserCreateDto;
import fan.company.springadvancedeop.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @PostMapping("/create")
    public ResponseEntity<Users> createUsers(@RequestBody UserCreateDto dto){
        Users users = usersService.createUsers(dto);
        return ResponseEntity.ok(users);
    }

}
