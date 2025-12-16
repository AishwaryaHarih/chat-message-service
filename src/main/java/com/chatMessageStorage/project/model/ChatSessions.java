package com.chatMessageStorage.project.model;

import java.time.Instant;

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
@Document(collection = "chatSession")
public class ChatSessions {
	@Id
	private String sessionId;
	private String userId;
	private String sessionName;
	private boolean isMarkedFavorite;
	private Instant createdDateTime = Instant.now();
	private Instant UpdatedDateTime = Instant.now();
}
