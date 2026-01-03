package com.example.jenkins_basics;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class JenkinsBasicsApplicationTests {

    private static final Logger log =
            LoggerFactory.getLogger(JenkinsBasicsApplicationTests.class);

    @Test
    void contextLoads() {
        log.info("Test case executing...");
        assertTrue(true);
    }
}
