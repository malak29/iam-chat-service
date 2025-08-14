package com.iam.chat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WebSocketMessage {
    private WebSocketMessageType type;
    private String chatroomId;
    private Object payload;
    private UUID senderId;
    private LocalDateTime timestamp;

    public enum WebSocketMessageType {
        NEW_MESSAGE,
        MESSAGE_EDITED,
        MESSAGE_DELETED,
        USER_JOINED,
        USER_LEFT,
        USER_TYPING,
        USER_STOPPED_TYPING,
        MESSAGE_READ,
        ROOM_UPDATED
    }
}
