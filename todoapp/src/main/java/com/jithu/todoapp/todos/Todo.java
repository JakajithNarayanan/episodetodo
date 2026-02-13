package com.jithu.todoapp.todos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="todos")
public class Todo {
@Id	
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String task;
private String description;

private boolean isStarted;
private boolean isGoingon;
private boolean isCompleted;
//
//@JsonIgnore
//private List<Todo> completedTodos;
//
//public List<Todo> getCompletedTodos() {
//	return completedTodos;
//}
//public void setCompletedTodos(List<Todo> completedTodos) {
//	this.completedTodos = completedTodos;
//}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getTask() {
	return task;
}
public void setTask(String task) {
	this.task = task;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public boolean isStarted() {
	return isStarted;
}
public void setStarted(boolean isStarted) {
	this.isStarted = isStarted;
}
public boolean isGoingon() {
	return isGoingon;
}
public void setGoingon(boolean isGoingon) {
	this.isGoingon = isGoingon;
}
public boolean isCompleted() {
	return isCompleted;
}
public void setCompleted(boolean isCompleted) {
	this.isCompleted = isCompleted;
}

}
