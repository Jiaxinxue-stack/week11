package com.example.myapplication.data;

import com.example.myapplication.model.Match;

import java.util.List;

public class MatchRepository extends Repository<Match> {

    public MatchRepository(List<Match> matches) {
        super(matches);
    }

    public List<Match> filterByTeam(String team) {
        return filter(match ->
                match.getHomeTeam().equalsIgnoreCase(team)
                        || match.getAwayTeam().equalsIgnoreCase(team));
    }
}