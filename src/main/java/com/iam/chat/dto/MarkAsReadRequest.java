package com.iam.chat.dto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarkAsReadRequest {
    @NotNull(message = "Message ID is required")
    private String messageId;
}
