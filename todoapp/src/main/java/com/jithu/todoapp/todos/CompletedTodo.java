package com.jithu.todoapp.todos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="Completed")
public class CompletedTodo {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private Long taskid;

private String task;
public Long getTaskid() {
	return taskid;
}
public void setTaskid(Long taskid) {
	this.taskid = taskid;
}
private String description;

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


}
