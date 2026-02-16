package com.example.todo.dtos;

public record TodoResDto(
        String id,
        String title,
        String description,
        Boolean isDone
) {
}
