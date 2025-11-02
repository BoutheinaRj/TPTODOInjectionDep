package com.esprit.Dependency.tpDependencyInjection.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esprit.Dependency.tpDependencyInjection.services.ToDoService;

@RestController
public class ToDoController {

	@Autowired
	private ToDoService toDoService;

	@GetMapping("/courses")
	public List<String> getCoursesList() {
		return toDoService.getCoursesList();
	}
}
