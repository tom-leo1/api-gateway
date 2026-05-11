package com.gateway.api_gateway.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("user")
public record User(
    @Id String userId,
    String username,
    String password
) {
}