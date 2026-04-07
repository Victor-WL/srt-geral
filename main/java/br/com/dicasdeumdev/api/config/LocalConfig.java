package br.com.dicasdeumdev.api.config;

import br.com.dicasdeumdev.api.domain.User;
import br.com.dicasdeumdev.api.repositories.UserRepositorie;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("local")
public class LocalConfig {

    @Autowired
    private UserRepositorie repository;

    @PostConstruct
    public void startDB() {
        User u1 = new User(null, "Victor", "email@gmail.com","123");
        User u2 = new User(null, "Victor2", "email2@gmail.com", "123");


        repository.saveAll(List.of(u1, u2));

    }

}
