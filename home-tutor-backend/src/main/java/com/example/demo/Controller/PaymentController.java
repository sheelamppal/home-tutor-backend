package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Payment;
import com.example.demo.Services.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
	
	@Autowired
	private PaymentService service;
	
	@PostMapping("/create")
	public Payment createPayment(@RequestBody Payment payment) {
		return service.createPayment(payment);
	}
	@PutMapping("/{id}/status")
	public Payment updateStatus(@PathVariable Long id, 
			                    @RequestParam String status,
			                    @RequestParam String transactionId) {
		return service.updateStatus(id, status, transactionId);
	}
  @GetMapping("/user/{userId}")
  public List<Payment> getPaymentByUser(@PathVariable Long userId){
	  return service.getPaymentsByUser(userId);
  }
}
