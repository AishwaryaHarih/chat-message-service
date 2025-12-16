package com.chatMessageStorage.project.model;

import java.time.Instant;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Document(collection = "chatMessages")
public class ChatMessages {
	
	@Id
	private String messageId;
	private String sessionId;
	private String sender;
	private String content;
	private Map<String, Object> context;
	private Instant createdDateTime = Instant.now();
	

}
