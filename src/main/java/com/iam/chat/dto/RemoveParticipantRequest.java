package com.iam.chat.dto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RemoveParticipantRequest {
    @NotNull(message = "Participant ID is required")
    private UUID participantId;
}