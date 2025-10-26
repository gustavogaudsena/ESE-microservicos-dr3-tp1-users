package br.com.infnet.user_api.service;

import br.com.infnet.user_api.model.Account;
import br.com.infnet.user_api.model.User;
import br.com.infnet.user_api.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final RestTemplate restTemplate;


    public User getUserById(UUID userId) {
        return repository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found: " + userId));
    }

    public Account getAccountByUserId(UUID userId) {
        User user = repository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        String url = "http://localhost:8081/" + user.getId();

        return restTemplate.getForObject(url, Account.class);
    }

    @Transactional()
    public User save(User user) {
        return repository.save(user);
    }


}
