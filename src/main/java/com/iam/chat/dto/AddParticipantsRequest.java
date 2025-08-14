package com.iam.chat.dto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddParticipantsRequest {
    @NotEmpty(message = "Participant list cannot be empty")
    private List<UUID> participantIds;
}
