package com.mvishal.AstraInspect.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class HelloController {

    @Operation(summary = "Say Hello", description = "Returns a simple hello message to verify the application is running.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful response")
    })
    @GetMapping("/hello")
    public String sayHello() {
        System.out.println("Hello");
        return "Hello World";
    }
}
