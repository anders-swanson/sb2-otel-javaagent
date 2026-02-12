package com.example.otel_example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
    private static final Logger log = LoggerFactory.getLogger(GreetingController.class);

    @GetMapping("/")
    public String greeting() {
        final String greeting = "Hello World!";
        log.info(greeting);
        return greeting;
    }
}
