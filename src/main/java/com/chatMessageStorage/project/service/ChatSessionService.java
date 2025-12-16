package com.chatMessageStorage.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;

import com.chatMessageStorage.project.model.ChatSessions;

public interface ChatSessionService {
	public ChatSessions createSession(String userId, String sessionName);
	public Optional<ChatSessions> getSessions(String sessionId);
	public List<ChatSessions> getSessionsByUserId(String userId, Pageable pageable);
	public ChatSessions updateSessionName(String sessionId, String updatedName);
	public ChatSessions toggleFavorite(String sessionId, boolean isMarkedFavorite);
	public void deleteSession(String sessionId);
}
	


