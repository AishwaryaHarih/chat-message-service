package com.chatMessageStorage.project.serviceImpl;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.MongoTemplate;

import com.chatMessageStorage.project.exception.ResourceNotFoundException;
import com.chatMessageStorage.project.model.ChatSessions;
import com.chatMessageStorage.project.model.Counter;
import com.chatMessageStorage.project.repo.ChatMessageRepository;
import com.chatMessageStorage.project.repo.ChatSessionRepository;
import com.chatMessageStorage.project.service.ChatSessionService;

@Service
public class ChatSessionsServiceImpl implements ChatSessionService {
	@Autowired
	ChatSessionRepository sessionRepo;
	@Autowired
	ChatMessageRepository messageRepo;
	@Autowired
    private MongoOperations mongoOps;
	  @Autowired
	    private MongoTemplate mongoTemplate;

	public ChatSessions createSession(String userId, String sessionName) {
		Long sessionId = next("chat_session");
		String id = String.valueOf(sessionId);
		ChatSessions session = ChatSessions.builder().sessionId(id).userId(userId)
				.sessionName(sessionName == null ? "New Chat" : sessionName).isMarkedFavorite(false)
				.createdDateTime(Instant.now()).UpdatedDateTime(Instant.now()).build();
		return sessionRepo.save(session);

	}

	public List<ChatSessions> getSessionsByUserId(String userId, Pageable pageable) {
		return sessionRepo.findByUserId(userId,pageable);

	}

    public long next(String name) {
        return mongoOps.findAndModify(
                Query.query(Criteria.where("_id").is(name)),
                new Update().inc("seq", 1),
                FindAndModifyOptions.options().upsert(true).returnNew(true),
                Counter.class
        ).getSeq();
    }
	
	public ChatSessions getSessions(String sessionId) {
        return sessionRepo.findBySessionId(sessionId);
    }

	public ChatSessions updateSessionName(String sessionId, String updatedName) {
		ChatSessions session = sessionRepo.findBySessionId(sessionId);
		if(session == null) {
			 new ResourceNotFoundException("Session not found");
		}
	    Query query = new Query(Criteria.where("sessionId").is(sessionId));
	    Update update = new Update();
	    update.set("sessionName", updatedName);
	    update.set("UpdatedDateTime", Instant.now());
	    return mongoTemplate.findAndModify(
	            query,
	            update,
	            FindAndModifyOptions.options().returnNew(true),
	            ChatSessions.class
	    );
	}

	public ChatSessions toggleFavorite(String sessionId, boolean isMarkedFavorite) {
		ChatSessions session = sessionRepo.findBySessionId(sessionId);
		if(session == null) {
			 new ResourceNotFoundException("Session not found");
		}
		 Query query = new Query(Criteria.where("sessionId").is(sessionId));
		    Update update = new Update();
		    update.set("isMarkedFavorite", isMarkedFavorite);
		    update.set("UpdatedDateTime", Instant.now());
		    return mongoTemplate.findAndModify(
		            query,
		            update,
		            FindAndModifyOptions.options().returnNew(true),
		            ChatSessions.class
		    );
	}

	public void deleteSession(String sessionId) {
		sessionRepo.deleteBySessionId(sessionId);
		messageRepo.deleteBySessionId(sessionId);
	}
}
