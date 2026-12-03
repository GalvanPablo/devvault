package com.devvault.api.controller;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class HealthController {

    @QueryMapping
    public String ping() {
        return "DevVault GraphQL está vivo y corriendo en Java 25!";
    }
}
