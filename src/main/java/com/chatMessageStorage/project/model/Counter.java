package com.chatMessageStorage.project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document("counter")
@Data
public class Counter {
    @Id
    private String id;
    private long seq;
}

