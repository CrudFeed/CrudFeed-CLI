package org.crudfeed.cli.ui;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.crudfeed.protocol.dto.account.ShowFriendsListDto;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class FriendsListCardCreator {
    @Getter
    public static final FriendsListCardCreator INSTANCE = new FriendsListCardCreator();

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String createFriendListCard(String jsonResponse) {
        if(jsonResponse == null || jsonResponse.isEmpty()) {
            return "No friends or error: " + jsonResponse;
        }

        try {
            List<ShowFriendsListDto> friends = objectMapper.readValue(jsonResponse, new TypeReference<>() {});

            DateTimeFormatter formatter = dateFormatter.withZone(ZoneId.systemDefault());

            if (friends.isEmpty()) {
                return "Friends list is empty.";
            }

            StringBuilder result = new StringBuilder();

            for (ShowFriendsListDto friend : friends) {
                result.append("\nFriend ID: ").append(friend.friendId())
                        .append("\nFriend Name: ").append(friend.friendName())
                        .append("\nConfirmed: IN THE FUTURE")
                        .append("\nLast seen:").append(friend.lastSeen())
                        .append("\n");
            }

            return result.toString();
        } catch (Exception e) {
            return "Failed to create friends list: " + jsonResponse;
        }
    }
}
