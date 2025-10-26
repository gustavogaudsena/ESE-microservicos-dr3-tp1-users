package br.com.infnet.user_api.controller;


import br.com.infnet.user_api.dto.UserDTO;
import br.com.infnet.user_api.model.Account;
import br.com.infnet.user_api.model.User;
import br.com.infnet.user_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping()
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable UUID userId) {
        return ResponseEntity.ok(service.getUserById(userId));
    }

    @GetMapping("/{userId}/account")
    public ResponseEntity<Account> getAccountByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(service.getAccountByUserId(userId));
    }

    @PostMapping()
    public ResponseEntity<User> create(@RequestBody UserDTO dto) {

        User user = new User();
        user.setEmail(dto.email());
        user.setName(dto.email());
        if (dto.phone() != null) user.setPhone(dto.phone());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));
    }

}
