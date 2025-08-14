package com.iam.chat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateChatRoomRequest {
    private String roomName;
    private String roomDescription;
    private Boolean isPrivate;
    private Integer maxParticipants;
}