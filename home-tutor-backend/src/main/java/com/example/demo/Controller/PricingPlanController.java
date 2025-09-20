package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.PricingPlan;
import com.example.demo.Services.PricingPlanServices;

@RestController
@RequestMapping("/api/plans")
public class PricingPlanController {

	@Autowired
	private PricingPlanServices service;
	
	@PostMapping("/create")
	public PricingPlan createPlan (@RequestBody PricingPlan plan) {
		return service.createPlan(plan);	
		}
	@GetMapping("/all")
	public List<PricingPlan> getAllPlans(){
		return service.getAllPlans();
	}
	@GetMapping("/{id}")
	public PricingPlan getPlanById(@PathVariable Long id) {
		return service.getPlanById(id);
	}
}
