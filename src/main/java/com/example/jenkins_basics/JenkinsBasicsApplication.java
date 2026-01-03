package com.example.jenkins_basics;

import jakarta.annotation.PostConstruct;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.logging.Logger;

@SpringBootApplication
public class JenkinsBasicsApplication {

    public static Logger logger = (Logger) LoggerFactory.getLogger(JenkinsBasicsApplication.class);
    @PostConstruct
    public void intt(){
        logger.info("Application started ...");
    }

	public static void main(String[] args) {
		SpringApplication.run(JenkinsBasicsApplication.class, args);
	}

}
