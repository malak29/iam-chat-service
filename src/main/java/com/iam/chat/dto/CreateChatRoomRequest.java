package com.iam.chat.dto;

import com.iam.chat.entity.ChatRoom;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// ===== Chat Room DTOs =====

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateChatRoomRequest {
    @NotBlank(message = "Room name is required")
    private String roomName;

    private String roomDescription;

    @NotNull(message = "Room type is required")
    private ChatRoom.RoomType roomType;

    @NotNull(message = "Organization ID is required")
    private Integer organizationId;

    private Integer departmentId; // Optional for ORG level rooms

    @NotEmpty(message = "At least one participant is required")
    private List<UUID> participants;

    private List<UUID> admins;

    private Boolean isPrivate = false;

    private Integer maxParticipants = 50;
}