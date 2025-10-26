package br.com.infnet.user_api.service;

import br.com.infnet.user_api.model.Account;
import br.com.infnet.user_api.model.User;
import br.com.infnet.user_api.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository repository;


    public User getUserById(UUID userId) {
        return repository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found: " + userId));
    }

    public Account getAccountByUserId(UUID userId) {
        User user = repository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        // Obtém a conta no serviço de banco.

        return new Account();
    }

    @Transactional()
    public User save(User user) {
        return repository.save(user);
    }


}
