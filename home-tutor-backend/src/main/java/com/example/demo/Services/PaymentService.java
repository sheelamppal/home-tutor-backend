package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Payment;
import com.example.demo.Repository.PaymentRepository;

@Service
public class PaymentService {

	@Autowired
	private PaymentRepository repo;
	public Payment createPayment(Payment payment) {
		payment.setStatus("PENDING");
		return repo.save(payment);
	}
	public Payment updateStatus(Long id, String status , String transactionId) {
		Payment pay = repo.findById(id).orElse(null);
		if(pay != null) {
			pay.setStatus(status);
			pay.setTransactionId(transactionId);
			return repo.save(pay);
		}
		return null;
	}
	public List<Payment> getPaymentsByUser(Long userId){
		return repo.findByUserId(userId);
	}
}
