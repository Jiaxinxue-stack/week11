package com.example.myapplication.data;

import com.example.myapplication.model.SoccerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    protected final List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    public Repository(List<T> initialItems) {
        this.items = new ArrayList<>();
        if (initialItems != null) {
            this.items.addAll(initialItems);
        }
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item");
        }
        items.add(item);
    }

    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate cannot be null");
        }

        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
}