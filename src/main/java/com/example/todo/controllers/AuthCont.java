package com.example.todo.controllers;

import com.example.todo.dtos.LoginReqDto;
import com.example.todo.dtos.RegisterReqDto;
import com.example.todo.dtos.TokenResDto;
import com.example.todo.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthCont {
    private final AuthService service;

    public AuthCont(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public TokenResDto login(
            @RequestBody LoginReqDto dto
    ) {
        return service.login(dto);
    }

    @PostMapping("/register")
    public TokenResDto register(
            @Valid @RequestBody RegisterReqDto dto
    ) {
        return service.register(dto);
    }
}