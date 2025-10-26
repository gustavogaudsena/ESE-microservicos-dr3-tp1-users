package br.com.infnet.user_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class Account {

    @Id
    @Column(nullable = false)
    private Integer accountNumber;

    @Column(nullable = false)
    private Integer agencyNumber;

    @Column(nullable = false)
    private Integer balance;

    @Column(nullable = false)
    private UUID userId;


    public Integer deposit(Integer amount) {
        balance += amount;
        return balance;
    }

    public Integer withdraw(Integer amount) throws IOException {
        if (amount > balance) {
            throw new IOException("Not enough funds");
        }

        balance -= amount;
        return balance;
    }

}
