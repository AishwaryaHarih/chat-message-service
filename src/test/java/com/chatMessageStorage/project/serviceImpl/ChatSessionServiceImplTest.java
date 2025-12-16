package com.chatMessageStorage.project.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.chatMessageStorage.project.exception.ResourceNotFoundException;
import com.chatMessageStorage.project.model.ChatSessions;
import com.chatMessageStorage.project.repo.ChatMessageRepository;
import com.chatMessageStorage.project.repo.ChatSessionRepository;

@ExtendWith(MockitoExtension.class)
public class ChatSessionServiceImplTest {

	@Mock
	private ChatSessionRepository sessionRepo;

	@Mock
	private ChatMessageRepository messageRepo;

	@InjectMocks
	private ChatSessionsServiceImpl chatSessionsService;

	@Test
	void createSession_shouldCreateAndReturnSession() {

		String userId = "user123";
		String sessionName = "My Chat";

		ChatSessions savedSession = ChatSessions.builder().userId(userId).sessionName(sessionName)
				.isMarkedFavorite(false).createdDateTime(Instant.now()).UpdatedDateTime(Instant.now()).build();

		when(sessionRepo.save(any(ChatSessions.class))).thenReturn(savedSession);

		ChatSessions result = chatSessionsService.createSession(userId, sessionName);

		assertNotNull(result);
		assertEquals(userId, result.getUserId());
		assertEquals(sessionName, result.getSessionName());
		assertFalse(result.isMarkedFavorite());

		verify(sessionRepo, times(1)).save(any(ChatSessions.class));
	}

	@Test
	void getSessionsByUserId_shouldReturnSessionsList() {

		String userId = "user123";
		Pageable pageable = PageRequest.of(0, 10);

		ChatSessions session1 = ChatSessions.builder().userId(userId).sessionName("Chat 1").build();
		ChatSessions session2 = ChatSessions.builder().userId(userId).sessionName("Chat 2").build();

		when(sessionRepo.findByUserId(userId, pageable)).thenReturn(List.of(session1, session2));

		List<ChatSessions> sessions = chatSessionsService.getSessionsByUserId(userId, pageable);

		assertEquals(2, sessions.size());
		verify(sessionRepo, times(1)).findByUserId(userId, pageable);
	}

	@Test
	void getSessions_shouldReturnSessionWhenExists() {
		// Arrange
		String sessionId = "session123";
		ChatSessions session = ChatSessions.builder().sessionName("Test").build();

		when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));

		// Act
		Optional<ChatSessions> result = chatSessionsService.getSessions(sessionId);

		// Assert
		assertTrue(result.isPresent());
		verify(sessionRepo).findById(sessionId);
	}

	@Test
	void updateSessionName_shouldUpdateAndReturnSession() {
		// Arrange
		String sessionId = "session123";
		ChatSessions session = ChatSessions.builder().sessionName("Old Name").build();

		when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));
		when(sessionRepo.save(any(ChatSessions.class))).thenReturn(session);

		// Act
		ChatSessions updated = chatSessionsService.updateSessionName(sessionId, "New Name");

		// Assert
		assertEquals("New Name", updated.getSessionName());
		verify(sessionRepo).save(session);
	}

	@Test
	void updateSessionName_shouldThrowException_whenSessionNotFound() {
		// Arrange
		when(sessionRepo.findById("invalid")).thenReturn(Optional.empty());

		// Act & Assert
		assertThrows(ResourceNotFoundException.class, () -> chatSessionsService.updateSessionName("invalid", "Name"));
	}

	@Test
	void toggleFavorite_shouldUpdateFavoriteFlag() {
		// Arrange
		String sessionId = "session123";
		ChatSessions session = ChatSessions.builder().isMarkedFavorite(false).build();

		when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));
		when(sessionRepo.save(any(ChatSessions.class))).thenReturn(session);

		// Act
		ChatSessions result = chatSessionsService.toggleFavorite(sessionId, true);

		// Assert
		assertTrue(result.isMarkedFavorite());
		verify(sessionRepo).save(session);
	}

	@Test
	void deleteSession_shouldDeleteSessionAndMessages() {
		// Arrange
		String sessionId = "session123";

		// Act
		chatSessionsService.deleteSession(sessionId);

		// Assert
		verify(sessionRepo, times(1)).deleteBySessionId(sessionId);
		verify(messageRepo, times(1)).deleteBySessionId(sessionId);
	}

}
