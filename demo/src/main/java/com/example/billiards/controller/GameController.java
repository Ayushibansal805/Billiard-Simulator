package com.example.billiards.controller;

import java.util.Collection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.billiards.model.GameSession;
import com.example.billiards.service.GameService;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    // ✅ CREATE GAME (Browser-friendly)
    // Example:
    // http://localhost:8080/api/game/create/Ayushi
    @GetMapping("/create/{name}")
    public String createGame(@PathVariable String name) {
        GameSession session = service.createSession();
        return "Game created for " + name + " | Session ID: " + session.getSessionId();
    }

    // ✅ UPDATE CUE VALUES
    // Example:
    // http://localhost:8080/api/game/update/SESSION_ID?angle=45&power=80
    @GetMapping("/update/{id}")
    public String updateGame(
            @PathVariable String id,
            @RequestParam double angle,
            @RequestParam double power
    ) {
        service.updateSession(id, angle, power);
        return "Updated session " + id;
    }

    // ✅ GET ALL ACTIVE SESSIONS
    // Example:
    // http://localhost:8080/api/game/all
    @GetMapping("/all")
    public Collection<GameSession> getAllGames() {
        return service.getAllSessions();
    }
}
