package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Message;
import com.example.demo.Repository.MessageRepository;

@Service
public class MessageServices {
	
	@Autowired
	private MessageRepository repo;
	
	public Message sendMessage(Message msg) {
		return repo.save(msg);
	}
	public List<Message> getConversation(Long senderId, Long receiverId){
		return repo.findBySenderIdAndReceiverId(senderId, receiverId);
		}
	public List<Message> getInbox(Long receiverId){
		return repo.findByReceiverId(receiverId);
	}
	

}
