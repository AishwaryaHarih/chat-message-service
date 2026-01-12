package com.chatMessageStorage.project.repo;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.chatMessageStorage.project.model.ChatSessions;

public interface ChatSessionRepository extends MongoRepository<ChatSessions, String> {
	List<ChatSessions> findByUserId(String userId, Pageable pageable);
	void deleteBySessionId(String sessionId);
	ChatSessions findBySessionId(String sessionId);
	

}
