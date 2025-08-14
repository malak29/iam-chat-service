package com.iam.chat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;set
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.iam.chat",
        "com.iam.common.config",
        "com.iam.common.exception",
        "com.iam.common.security",
        "com.iam.common.jwt"
})
@EnableR2dbcRepositories(basePackages = "com.iam.common.repository")
@EnableReactiveMongoRepositories(basePackages = "com.iam.chat.repository")
@EntityScan(basePackages = "com.iam.common.entity")
public class ChatServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatServiceApplication.class, args);
    }
}