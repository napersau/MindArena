package com.mindarena.mindarena_backend.service;


import com.mindarena.mindarena_backend.entity.WebSocketSession;

import java.util.List;

public interface WebSocketSessionService {
    WebSocketSession create(WebSocketSession webSocketSession);
    Long deleteSession(String sessionId);
    List<Long> getOnlineUsers();
    void handleTypingStatus(Long conversationId, Long userId, Boolean isTyping);
    String getSessionIdForUser(Long userId);
    Long getUserIdBySessionId(String sessionId);
}
