package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.PricingPlan;
import com.example.demo.Repository.PricingPlanRepository;
@Service
public class PricingPlanServices {

	@Autowired
	private PricingPlanRepository repo;
	   public PricingPlan createPlan(PricingPlan plan) {
		   return repo.save(plan);
	   }
	   public List<PricingPlan> getAllPlans(){
		   return repo.findAll();
	   }
	   public PricingPlan getPlanById(Long id) {
		   return repo.findById(id).orElse(null);
	   }
	
	
}
