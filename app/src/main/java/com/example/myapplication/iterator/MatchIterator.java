package com.example.myapplication.iterator;

import com.example.myapplication.model.Match;

import java.util.List;

public class MatchIterator implements CustomIterator<Match> {
    private final List<Match> matches;
    private int position = 0;

    public MatchIterator(List<Match> matches) {
        if (matches == null) {
            throw new IllegalArgumentException("Matches list cannot be null");
        }
        this.matches = matches;
    }

    @Override
    public boolean hasNext() {
        return position < matches.size();
    }

    @Override
    public Match next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more matches available");
        }
        return matches.get(position++);
    }
}