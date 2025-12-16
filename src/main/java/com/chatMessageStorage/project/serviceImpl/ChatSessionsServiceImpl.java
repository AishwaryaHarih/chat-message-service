package com.chatMessageStorage.project.serviceImpl;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.chatMessageStorage.project.exception.ResourceNotFoundException;
import com.chatMessageStorage.project.model.ChatSessions;
import com.chatMessageStorage.project.repo.ChatMessageRepository;
import com.chatMessageStorage.project.repo.ChatSessionRepository;
import com.chatMessageStorage.project.service.ChatSessionService;

@Service
public class ChatSessionsServiceImpl implements ChatSessionService {
	@Autowired
	ChatSessionRepository sessionRepo;
	@Autowired
	ChatMessageRepository messageRepo;

	public ChatSessions createSession(String userId, String sessionName) {
		ChatSessions session = ChatSessions.builder().userId(userId)
				.sessionName(sessionName == null ? "New Chat" : sessionName).isMarkedFavorite(false)
				.createdDateTime(Instant.now()).UpdatedDateTime(Instant.now()).build();
		return sessionRepo.save(session);

	}

	public List<ChatSessions> getSessionsByUserId(String userId, Pageable pageable) {
		return sessionRepo.findByUserId(userId,pageable);

	}
	
	public Optional<ChatSessions> getSessions(String sessionId) {
        return sessionRepo.findById(sessionId);
    }

	public ChatSessions updateSessionName(String sessionId, String updatedName) {
		ChatSessions session = sessionRepo.findById(sessionId)
				.orElseThrow(() -> new ResourceNotFoundException("Session not found"));
		session.setSessionName(updatedName);
		session.setUpdatedDateTime(Instant.now());
		return sessionRepo.save(session);
	}

	public ChatSessions toggleFavorite(String sessionId, boolean isMarkedFavorite) {
		ChatSessions session = sessionRepo.findById(sessionId)
				.orElseThrow(() -> new ResourceNotFoundException("Session not found"));
		session.setMarkedFavorite(isMarkedFavorite);
		session.setUpdatedDateTime(Instant.now());
		return sessionRepo.save(session);
	}

	public void deleteSession(String sessionId) {
		sessionRepo.deleteBySessionId(sessionId);
		messageRepo.deleteBySessionId(sessionId);
	}
}
