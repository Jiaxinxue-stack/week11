package com.example.myapplication.data;

import com.example.myapplication.model.Team;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    public TeamRepository(List<Team> teams) {
        super(teams);
    }

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }
}