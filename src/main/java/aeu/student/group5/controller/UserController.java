package aeu.student.group5.controller;

import aeu.student.group5.model.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping
    public List<User> getAllUsers() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<User>> typeReference = new TypeReference<>() {};
        InputStream inputStream = getClass().getResourceAsStream("/users.json");
        return mapper.readValue(inputStream, typeReference);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<User>> typeReference = new TypeReference<>() {};
        InputStream inputStream = getClass().getResourceAsStream("/users.json");
        List<User> users = mapper.readValue(inputStream, typeReference);
        return users.stream()
                .filter(u -> u.getUserid() == id)
                .findFirst()
                .orElse(null);
    }
}
