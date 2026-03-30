package com.example.myapplication.model;

public class Team implements SoccerEntity {
    private final String id;
    private final String name;
    private final String country;
    private final String league;

    public Team(String id, String name, String country, String league) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Team id cannot be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be empty");
        }

        this.id = id;
        this.name = name;
        this.country = country;
        this.league = league;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }
}