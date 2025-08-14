package com.iam.chat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessageResponse {
    private String id;
    private String chatroomId;
    private UUID senderId;
    private String senderName;
    private String messageContent;
    private ChatMessage.MessageType messageType;
    private String replyToMessageId;
    private ChatMessageResponse replyToMessage; // Populated if replying
    private List<AttachmentResponse> attachments;
    private Boolean isEdited;
    private LocalDateTime editedAt;
    private Boolean isDeleted;
    private LocalDateTime createdAt;
    private List<MessageReadResponse> readBy;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttachmentResponse {
        private String fileName;
        private String fileUrl;
        private String fileType;
        private Long fileSize;
        private LocalDateTime uploadedAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageReadResponse {
        private UUID userId;
        private String userName;
        private LocalDateTime readAt;
    }
}
