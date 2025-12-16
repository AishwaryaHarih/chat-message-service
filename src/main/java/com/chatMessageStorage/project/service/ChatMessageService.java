package com.chatMessageStorage.project.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.chatMessageStorage.project.DTO.AddChatMessageDTO;
import com.chatMessageStorage.project.model.ChatMessages;

public interface ChatMessageService {
	public ChatMessages addMessage(String sessionId, AddChatMessageDTO messageReq);
	public List<ChatMessages> getMessages(String sessionId, Pageable pageable) ;
}
