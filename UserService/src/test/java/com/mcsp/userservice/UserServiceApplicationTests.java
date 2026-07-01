package com.mcsp.userservice;
import com.mcsp.userservice.Entity.User;
import com.mcsp.userservice.Repos.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
@RequiredArgsConstructor
class UserServiceApplicationTests {
    private final UserRepo userRepo;
    public static final int NUMBER_OF_USERS = 100;
    @Test
    void contextLoads() {
    }

    @Test
    void createUsers() {
        for(int i = 0; i < NUMBER_OF_USERS; i++) {
            var user = User.builder()
                    .name("User " + i)
                    .surname("Surname " + i)
                    .email("user" + i + "@example.com")
                    .address("Address " + i)
                    .alerting(i % 2 == 0)
                    .energyAlertingThreshold(100 + i * 10)
                    .build();
            userRepo.save(user);
        }
    }
}