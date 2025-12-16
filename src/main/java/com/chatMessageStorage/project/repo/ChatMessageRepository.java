package com.chatMessageStorage.project.repo;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.chatMessageStorage.project.model.ChatMessages;

public interface ChatMessageRepository extends MongoRepository<ChatMessages, String> {
	List<ChatMessages> findBySessionIdOrderByCreatedDateTimeAsc(String sessionId, Pageable pageable);

	void deleteBySessionId(String sessionId);

}
