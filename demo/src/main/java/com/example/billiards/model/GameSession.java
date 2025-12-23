package com.example.billiards.model;

public class GameSession {

    private String sessionId;
    private double cueAngle;
    private double cuePower;

    public GameSession(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public double getCueAngle() {
        return cueAngle;
    }

    public void setCueAngle(double cueAngle) {
        this.cueAngle = cueAngle;
    }

    public double getCuePower() {
        return cuePower;
    }

    public void setCuePower(double cuePower) {
        this.cuePower = cuePower;
    }
}
