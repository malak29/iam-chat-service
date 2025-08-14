
package com.iam.chat.dto;

import com.iam.chat.entity.ChatRoom;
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
public class ChatRoomResponse {
    private String id;
    private String roomName;
    private String roomDescription;
    private ChatRoom.RoomType roomType;
    private UUID createdBy;
    private String createdByName; // Fetched from User service
    private Integer organizationId;
    private Integer departmentId;
    private List<ParticipantInfo> participants;
    private List<UUID> admins;
    private Boolean isActive;
    private Boolean isPrivate;
    private Integer maxParticipants;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastMessageAt;
    private Long unreadCount;
    private ChatMessageResponse lastMessage;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ParticipantInfo {
        private UUID userId;
        private String name;
        private String email;
        private Boolean isOnline;
        private LocalDateTime joinedAt;
    }
}
