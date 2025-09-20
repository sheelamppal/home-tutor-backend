package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
	List<Message> findBySenderIdAndReceiverId(Long senderId, Long receiverId);

	
List<Message> findByReceiverId(Long receiverId);
}
