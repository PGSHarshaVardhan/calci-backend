package com.klu.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping
@CrossOrigin("*")
public class ArithmeticCalculator {
	@GetMapping("path")
	public String getMethodName(@RequestParam String param) {
		return new String();
	}
	
	@GetMapping("/{a}/{b}")
	public String add(@PathVariable int a,@PathVariable int b) {
		return "Addition :"+(a+b);
	}
	
	@GetMapping("/{a}/{b}")
	public String sub(@PathVariable int a,@PathVariable int b) {
		return "Subtraction :"+(a-b);
	}
	

}
