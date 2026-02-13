package com.jithu.todoapp.todos;

import java.util.List;

import org.aspectj.weaver.tools.cache.AsynchronousFileCacheBacking.UpdateIndexCommand;
import org.springframework.stereotype.Service;
import com.jithu.todoapp.todos.Todo;
import com.jithu.todoapp.todos.exception.ResourceNotFoundException;
import com.jithu.todoapp.todos.CompletedTodoRepository;
import com.jithu.todoapp.todos.CompletedTodo;

@Service
public class TodoService {

	private final TodoRepository repo;
	
	private final CompletedTodoRepository ctrepo;
	
	public TodoService(TodoRepository repo, CompletedTodoRepository ctrepo) {
		this.repo=repo;
		this.ctrepo = ctrepo;
	}
	
	public List<Todo> getAllTodo(){
		return repo.findAll();
	}
	
	public Todo getSingleTodo(Long id) throws ResourceNotFoundException {
		return repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("The todo is not here"));
		
	}
	
	public Todo createTodo(Todo tod) {
		return repo.save(tod);
	}
	
	public Todo updateTodo(Long id, Todo tod) throws ResourceNotFoundException {
	 Todo t= getSingleTodo(id);
	 t.setTask(tod.getTask());
	 t.setDescription(tod.getDescription());
	 t.setStarted(tod.isStarted());
	 t.setGoingon(tod.isGoingon());
	 
	 return repo.save(t);
	}
	
	public void UpdateCompleted(Long id , Todo tod) throws ResourceNotFoundException {

	    Todo existing = repo.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));

	    CompletedTodo completed = new CompletedTodo();
	    completed.setTask(tod.getTask());
	    completed.setDescription(tod.getDescription());
	    completed.setTaskid(tod.getId());

	    ctrepo.save(completed);

	    repo.delete(existing);
	}
	
	public List<CompletedTodo> getCompletedTodos(){
		return ctrepo.findAll();
	}
	
	public void DeleteTodo(Long id) {
		repo.deleteById(id);
	}
	
	public void DeleteCompletedTodo(Long id) {
		ctrepo.deleteById(id);
		
	}
	
}
