package com.chatMessageStorage.project.DTO;
import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AddChatMessageDTO {
	@NotBlank
	private String sender;
	private String content;
	private Map<String, Object> context;
}
