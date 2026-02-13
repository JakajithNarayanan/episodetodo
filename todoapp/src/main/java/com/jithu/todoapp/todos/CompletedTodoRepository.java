package com.jithu.todoapp.todos;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompletedTodoRepository extends JpaRepository<CompletedTodo, Long> {

}
