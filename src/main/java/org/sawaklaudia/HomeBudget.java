package org.sawaklaudia;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableEncryptableProperties
@SpringBootApplication
public class HomeBudget {
    public static void main(String[] args) {
        SpringApplication.run(HomeBudget.class, args);
    }
}