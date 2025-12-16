package com.chatMessageStorage.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chatMessageStorage.project.DTO.AddChatMessageDTO;
import com.chatMessageStorage.project.model.ChatMessages;
import com.chatMessageStorage.project.service.ChatMessageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/chatMessageStorage/{sessionId}/messages")
public class ChatMessageController {

	@Autowired
	ChatMessageService messageService;

	@PostMapping
	public ResponseEntity<ChatMessages> addMessages(@PathVariable String sessionId,
			@Valid @RequestBody AddChatMessageDTO addChatMessageReq) {
		ChatMessages message = messageService.addMessage(sessionId, addChatMessageReq);
		return ResponseEntity.ok(message);
	}

	@GetMapping
	public ResponseEntity<?> list(@PathVariable String sessionId, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "20") int size) {
		return ResponseEntity.ok(messageService.getMessages(sessionId, PageRequest.of(page, size)));

	}

}
