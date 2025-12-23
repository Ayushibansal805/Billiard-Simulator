package com.example.billiards.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.billiards.model.GameSession;

@Service
public class GameService {

    private final Map<String, GameSession> sessions = new HashMap<>();

    // Create & save session
    public GameSession createSession() {
        String id = UUID.randomUUID().toString();
        GameSession session = new GameSession(id);
        sessions.put(id, session);
        return session;
    }

    // Explicit save (used by controller)
    public void saveSession(GameSession session) {
        sessions.put(session.getSessionId(), session);
    }

    // Update session
    public void updateSession(String id, double angle, double power) {
        GameSession session = sessions.get(id);
        if (session != null) {
            session.setCueAngle(angle);
            session.setCuePower(power);
        }
    }

    // Fetch all sessions
    public Collection<GameSession> getAllSessions() {
        return sessions.values();
    }
}
