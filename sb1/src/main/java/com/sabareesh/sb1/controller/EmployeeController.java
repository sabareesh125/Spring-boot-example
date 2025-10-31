package com.sabareesh.sb1.controller;

import com.sabareesh.sb1.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {

	private final EmployeeRepository employeeRepository;

	public EmployeeController(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@GetMapping({"/", "/index"})
	public String index(Model model) {
		model.addAttribute("employees", employeeRepository.findAll());
		return "index";
	}
}

