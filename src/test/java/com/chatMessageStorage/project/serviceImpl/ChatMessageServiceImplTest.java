package com.chatMessageStorage.project.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import com.chatMessageStorage.project.DTO.AddChatMessageDTO;
import com.chatMessageStorage.project.model.ChatMessages;
import com.chatMessageStorage.project.repo.ChatMessageRepository;

@ExtendWith(MockitoExtension.class)
public class ChatMessageServiceImplTest {
	@Mock
	private ChatMessageRepository messageRepo;

	@InjectMocks
	private ChatMessageServiceImpl chatMessageService;

	@Test
	void addMessage_shouldSaveAndReturnMessage() {
		String sessionId = "session123";

		AddChatMessageDTO dto = new AddChatMessageDTO();
		dto.setSender("user");
		dto.setContent("Hello AI");
		dto.setContext(Map.of("doc", "sample"));

		ChatMessages savedMessage = ChatMessages.builder().sessionId(sessionId).sender("user").content("Hello AI")
				.context(dto.getContext()).createdDateTime(Instant.now()).build();

		when(messageRepo.save(any(ChatMessages.class))).thenReturn(savedMessage);

		ChatMessages result = chatMessageService.addMessage(sessionId, dto);

		assertNotNull(result);
		assertEquals("user", result.getSender());
		assertEquals("Hello AI", result.getContent());
		assertEquals(sessionId, result.getSessionId());

		verify(messageRepo, times(1)).save(any(ChatMessages.class));
	}

	@Test
	void getMessages_shouldReturnMessagesList() {

		String sessionId = "session123";
		PageRequest pageable = PageRequest.of(0, 10);

		ChatMessages msg1 = ChatMessages.builder().sessionId(sessionId).sender("user").content("Hi")
				.createdDateTime(Instant.now()).build();

		ChatMessages msg2 = ChatMessages.builder().sessionId(sessionId).sender("ai").content("Hello!")
				.createdDateTime(Instant.now()).build();

		when(messageRepo.findBySessionIdOrderByCreatedDateTimeAsc(sessionId, pageable)).thenReturn(List.of(msg1, msg2));

		List<ChatMessages> messages = chatMessageService.getMessages(sessionId, pageable);

		assertNotNull(messages);
		assertEquals(2, messages.size());
		assertEquals("Hi", messages.get(0).getContent());

		verify(messageRepo, times(1)).findBySessionIdOrderByCreatedDateTimeAsc(sessionId, pageable);
	}

}
