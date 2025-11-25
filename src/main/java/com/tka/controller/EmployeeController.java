package com.tka.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.tka.model.Employee;


@RestController
public class EmployeeController {
	@RequestMapping(value="/register",method=RequestMethod.POST)
	public Object registerEmployee(@RequestBody Employee Employee) {
		System.out.println(Employee);
		return Employee;
	}
}
