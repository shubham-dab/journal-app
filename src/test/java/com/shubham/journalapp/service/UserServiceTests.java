package com.shubham.journalapp.service;

import com.shubham.journalapp.entity.User;
import com.shubham.journalapp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Disabled("temporarily disabled")
    @ParameterizedTest
    @ValueSource(strings = {
            "ram",
            "shyam",
            "shubham"
    })
    public void testFindByUsername(String name) {
//        User user = userRepository.findByUsername("ram");
        assertNotNull(userRepository.findByUsername(name));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "3,3,9",
            "1,1,2",
            "2,10,12"
    })
    public void test(int a, int b, int expected) {
        assertEquals(expected, a + b);
    }
}
