package com.example.todolist;

import org.springframework.data.jpa.repository.JpaRepository;

// We extend JpaRepository and tell it we are working with 'Todo' items
// and their ID is of type 'Long'.
public interface TodoRepository extends JpaRepository<Todo, Long> {
}