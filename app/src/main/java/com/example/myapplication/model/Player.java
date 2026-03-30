package com.example.myapplication.model;

public class Player implements SoccerEntity {
    private final String id;
    private final String name;
    private final String position;
    private final String team;

    public Player(String id, String name, String position, String team) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Player id cannot be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be empty");
        }

        this.id = id;
        this.name = name;
        this.position = position;
        this.team = team;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }
}