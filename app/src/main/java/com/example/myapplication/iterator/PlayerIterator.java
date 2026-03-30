package com.example.myapplication.iterator;

import com.example.myapplication.model.Player;

import java.util.List;

public class PlayerIterator implements CustomIterator<Player> {
    private final List<Player> players;
    private int position = 0;

    public PlayerIterator(List<Player> players) {
        if (players == null) {
            throw new IllegalArgumentException("Players list cannot be null");
        }
        this.players = players;
    }

    @Override
    public boolean hasNext() {
        return position < players.size();
    }

    @Override
    public Player next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more players available");
        }
        return players.get(position++);
    }
}