package com.example.demo.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.beans.Movie;

@RestController
public class Controller {
String endPoint="http://localhost:8081/movies";
@Autowired
	RestTemplate rt;
@GetMapping("/notification")
String welcomrMsg() {
	String m=rt.getForObject("http://localhost:8081//greet", String.class);
	m=m+" with consumer code ";
	return m;
}
@GetMapping("/cosume")
	List<Movie> l(){
	List<Movie> m=Arrays.asList(rt.getForObject(endPoint, Movie[].class));
	return m;
}
}
