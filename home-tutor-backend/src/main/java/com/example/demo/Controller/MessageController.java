package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Message;
import com.example.demo.Services.MessageServices;

@RestController
@RequestMapping("/api/message")
public class MessageController {
	
	@Autowired
	private MessageServices service;
	
@PostMapping("/send")
public Message send(@RequestBody Message msg) {
	return service.sendMessage(msg);
}

@GetMapping("/conversation")
public List<Message> getConversation(@RequestParam Long senderId, @RequestParam Long receiverId){
	return service.getConversation(senderId, receiverId);
}
@GetMapping("/inbox/{receiverId}")
public List<Message> getInbox(@PathVariable Long receiverId){
	return service.getInbox(receiverId);
}
}
