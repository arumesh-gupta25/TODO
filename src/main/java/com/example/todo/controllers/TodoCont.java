package com.example.todo.controllers;

import com.example.todo.dtos.TodoReqDto;
import com.example.todo.dtos.TodoResDto;
import com.example.todo.dtos.UpdateTodoReqDto;
import com.example.todo.services.TodoService;
import com.example.todo.utils.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/todo")
public class TodoCont {
    private final TodoService service;
    private final JwtUtil jwtUtil;

    public TodoCont(TodoService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    private String checkToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Unauthorized! Token not provided!");
        }

        String token = authHeader.substring(7);

        return jwtUtil.validateTokenAndGetId(token);
    }

    @GetMapping("/")
    public List<TodoResDto> getAllTodo(
            @RequestHeader(value = "Authorization", required = true) String authHeader
    ) {
        String id = checkToken(authHeader);
        return service.getAllTodos(id);
    }

    @PostMapping("/")
    public TodoResDto createTodo(
            @RequestHeader(value = "Authorization", required = true) String authHeader,
            @Valid @RequestBody TodoReqDto dto
    ) {
        String userId = checkToken(authHeader);
        return service.createTodo(userId, dto);
    }

    @PatchMapping("/update")
    public TodoResDto update(
            @RequestHeader(value = "Authorization", required = true) String authHeader,
            @Valid @RequestBody UpdateTodoReqDto dto
    ) {
        return service.updateTodo(checkToken(authHeader), dto);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @RequestHeader(value = "Authorization", required = true) String authHeader,
            @PathVariable String id
    ) {
        String token = checkToken(authHeader);
        service.deleteTodo(token, id);
        return "Todo deleted successfully";
    }
}
