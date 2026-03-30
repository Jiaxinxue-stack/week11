package com.example.myapplication.iterator;

import com.example.myapplication.model.Team;

import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int position = 0;

    public TeamIterator(List<Team> teams) {
        if (teams == null) {
            throw new IllegalArgumentException("Teams list cannot be null");
        }
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return position < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more teams available");
        }
        return teams.get(position++);
    }
}