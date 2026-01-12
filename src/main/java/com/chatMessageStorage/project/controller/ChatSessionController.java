package com.chatMessageStorage.project.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chatMessageStorage.project.DTO.CreateSessionDTO;
import com.chatMessageStorage.project.exception.ResourceNotFoundException;
import com.chatMessageStorage.project.model.ChatSessions;
import com.chatMessageStorage.project.service.ChatSessionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/chatService/sessions")
public class ChatSessionController {

	@Autowired
	ChatSessionService chatSessionService;

	@PostMapping
	public ResponseEntity<ChatSessions> createSession(@Valid @RequestBody CreateSessionDTO createsessionReq) {
		ChatSessions sessions = chatSessionService.createSession(createsessionReq.getUserId(),
				createsessionReq.getSessionName());
		return ResponseEntity.ok(sessions);

	}

	@GetMapping("/{sessionIds}")
	public ResponseEntity<ChatSessions> getSessions(@PathVariable String sessionIds) {
		ChatSessions session = chatSessionService.getSessions(sessionIds);
		if(session == null) {
			return ResponseEntity.notFound().build();
		}else
			return ResponseEntity.ok(session);

	}

	@GetMapping
	public ResponseEntity<?> getSessionsByUserId(@RequestParam String userId,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
		return ResponseEntity.ok(chatSessionService.getSessionsByUserId(userId, PageRequest.of(page, size)));
	}

	@PatchMapping("/{sessionIds}/rename")
	public ResponseEntity<ChatSessions> renameSession(@PathVariable String sessionIds,
			@RequestBody java.util.Map<String, String> reqbBody) {
		String sessionName = reqbBody.get("sessionName");
		return ResponseEntity.ok(chatSessionService.updateSessionName(sessionIds, sessionName));
	}

	@PatchMapping("/{sessionIds}/favorite")
	public ResponseEntity<ChatSessions> isMarkedFavorite(@PathVariable String sessionIds,
			@RequestBody java.util.Map<String, Boolean> reqbBody) {
		Boolean isFavorite = reqbBody.get("isMarkedAsFavorite");
		return ResponseEntity.ok(chatSessionService.toggleFavorite(sessionIds, isFavorite != null && isFavorite));
	}

	@DeleteMapping("/{sessionIds}")
	public ResponseEntity<Void> delete(@PathVariable String sessionIds) {
		chatSessionService.deleteSession(sessionIds);
		return ResponseEntity.noContent().build();
	}

}