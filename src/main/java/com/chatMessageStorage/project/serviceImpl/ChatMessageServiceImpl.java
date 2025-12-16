package com.chatMessageStorage.project.serviceImpl;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.chatMessageStorage.project.DTO.AddChatMessageDTO;
import com.chatMessageStorage.project.model.ChatMessages;
import com.chatMessageStorage.project.repo.ChatMessageRepository;
import com.chatMessageStorage.project.service.ChatMessageService;

@Service
public class ChatMessageServiceImpl implements ChatMessageService {

	@Autowired
	ChatMessageRepository messageRepo;

	public ChatMessages addMessage(String sessionId, AddChatMessageDTO messageReq) {
		ChatMessages message = ChatMessages.builder().sessionId(sessionId).sender(messageReq.getSender())
				.content(messageReq.getContent()).context(messageReq.getContext()).createdDateTime(Instant.now())
				.build();
		return messageRepo.save(message);
	}

	public List<ChatMessages> getMessages(String sessionId, Pageable pageable) {
		return messageRepo.findBySessionIdOrderByCreatedDateTimeAsc(sessionId, pageable);

	}
}
