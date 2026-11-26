package dev.code.shop;

import dev.code.shop.users.User;
import dev.code.shop.users.UserRepository;
import dev.code.shop.users.UserRole;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }

    @Bean
    ApplicationRunner init(UserRepository userRepository, PasswordEncoder encoder) {
        return args -> {
            User user = new User("David","dvd@gmail.com", List.of(UserRole.ADMIN),encoder.encode("passwd"));
            User user1 = new User("Alex","alex@gmail.com", List.of(UserRole.USER),encoder.encode("passwd"));

            userRepository.save(user);
            userRepository.save(user1);
        };
    }

}
