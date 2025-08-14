package com.iam.chat.dto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageRequest {
    @NotBlank(message = "Message content is required")
    private String messageContent;

    private ChatMessage.MessageType messageType = ChatMessage.MessageType.TEXT;

    private String replyToMessageId; // For threaded replies

    private List<AttachmentRequest> attachments;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttachmentRequest {
        private String fileName;
        private String fileUrl;
        private String fileType;
        private Long fileSize;
    }
}
