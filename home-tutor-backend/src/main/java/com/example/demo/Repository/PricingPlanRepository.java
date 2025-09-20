package com.example.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.PricingPlan;
public interface PricingPlanRepository extends JpaRepository<PricingPlan, Long> {

}
