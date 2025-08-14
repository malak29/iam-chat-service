package com.iam.chat.repository;

import com.iam.chat.entity.ChatRoom;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface ChatRoomRepository extends ReactiveMongoRepository<ChatRoom, String> {

    // Find rooms where user is a participant
    @Query("{'participants': ?0}")
    Flux<ChatRoom> findByParticipantsContaining(UUID userId);

    // Find rooms by organization
    Flux<ChatRoom> findByOrganizationIdAndIsActiveTrue(Integer organizationId);

    // Find rooms by department
    Flux<ChatRoom> findByDepartmentIdAndIsActiveTrue(Integer departmentId);

    // Find direct rooms between two users
    @Query("{'roomType': 'DIRECT', 'participants': {'$all': [?0, ?1]}}")
    Mono<ChatRoom> findDirectRoomBetweenUsers(UUID user1, UUID user2);

    // Find public rooms in organization
    @Query("{'organizationId': ?0, 'isPrivate': false, 'isActive': true}")
    Flux<ChatRoom> findPublicRoomsInOrganization(Integer organizationId);

    // Find rooms created by user
    Flux<ChatRoom> findByCreatedByAndIsActiveTrue(UUID createdBy);

    // Find rooms by type and organization
    Flux<ChatRoom> findByRoomTypeAndOrganizationIdAndIsActiveTrue(
            ChatRoom.RoomType roomType, Integer organizationId);

    // Count participants in room
    @Query(value = "{'_id': ?0}", count = true)
    Mono<Long> countParticipantsInRoom(String roomId);

    // Search rooms by name
    @Query("{'roomName': {'$regex': ?0, '$options': 'i'}, 'organizationId': ?1, 'isActive': true}")
    Flux<ChatRoom> searchRoomsByName(String roomName, Integer organizationId);
}