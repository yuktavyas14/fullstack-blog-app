package blog.com.example.blog.controller;


import blog.com.example.blog.entity.User;
import blog.com.example.blog.repositiory.UserRepositiory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepositiory userRepositiory;

    public UserController(UserRepositiory userRepositiory) {
        this.userRepositiory = userRepositiory;
    }
    // when we initlize somthing then object call and asssign varible to object without final
    // we can reassgin object UserRepository to null or any other but if final then cant reassign

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = userRepositiory.findAll();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        User save = userRepositiory.save(user);
        return new ResponseEntity<>(save, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user){
        User save = userRepositiory.save(user);
        return new ResponseEntity<>(save, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable Long id){
        userRepositiory.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
