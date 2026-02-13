package com.jithu.todoapp.todos;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.jithu.todoapp.todos.TodoService;
import com.jithu.todoapp.todos.exception.ResourceNotFoundException;
import com.jithu.todoapp.todos.Todo;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/todos")
public class TodoContoller {

	private final TodoService service;
	public TodoContoller(TodoService service) {
		this.service=service;
	}
	
	@GetMapping
	public List<Todo> getAll(){
		return service.getAllTodo();
	}
 @GetMapping("/{id}")
 public Todo getOne(@PathVariable Long id) throws ResourceNotFoundException {
	 return service.getSingleTodo(id);
 }
 
 @PostMapping
 public ResponseEntity<Todo> create(@RequestBody Todo tod) {
	return ResponseEntity.ok(service.createTodo(tod));
 }
 
 @PutMapping("/{id}")
 public Todo update(@PathVariable Long id, @RequestBody Todo tod) throws ResourceNotFoundException {
	 return   service.updateTodo(id, tod);
	
 }
 
@DeleteMapping("/{id}")
public String Delete(@PathVariable Long id) {
	  service.DeleteTodo(id);
    return "Todo Deleted";
 }
 
@GetMapping("/completedtodos")
public List<CompletedTodo> getAllCompletedTodos(){
	return service.getCompletedTodos();
}

@PostMapping("/completedtodos/{id}")
public void updateCompleted(@PathVariable Long id, @RequestBody Todo tod) throws ResourceNotFoundException {
	service.UpdateCompleted(id, tod);
}
 
@DeleteMapping("/completedtodos/{id}")
public String deleteCompletedtodos(@PathVariable Long id) {
 service.DeleteCompletedTodo(id);
  return "Completed todo deleted";
}
 
}
