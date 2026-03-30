package com.example.myapplication.data;

import com.example.myapplication.model.Player;

import java.util.List;

public class PlayerRepository extends Repository<Player> {

    public PlayerRepository(List<Player> players) {
        super(players);
    }

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equalsIgnoreCase(team));
    }
}