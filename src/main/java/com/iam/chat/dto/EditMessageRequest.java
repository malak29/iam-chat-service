package com.iam.chat.dto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EditMessageRequest {
    @NotBlank(message = "Message content is required")
    private String messageContent;
}
