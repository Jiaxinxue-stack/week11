package com.example.myapplication.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapter.PlayerAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.data.PlayerRepository;
import com.example.myapplication.iterator.PlayerIterator;
import com.example.myapplication.model.Player;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlayersFragment extends Fragment {

    private PlayerAdapter adapter;
    private PlayerRepository repository;
    private List<Player> allPlayers;

    public static PlayersFragment newInstance() {
        return new PlayersFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_players, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerPlayers);
        TextInputEditText etSearch = view.findViewById(R.id.etSearchPlayer);
        Button btnFilter = view.findViewById(R.id.btnFilterPlayer);
        Button btnSort = view.findViewById(R.id.btnSortPlayer);
        Button btnIterator = view.findViewById(R.id.btnIteratorPlayer);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PlayerAdapter();
        recyclerView.setAdapter(adapter);

        DataProvider provider = new DataProvider();
        allPlayers = provider.createSamplePlayers();
        repository = new PlayerRepository(allPlayers);

        adapter.setPlayers(allPlayers);

        btnFilter.setOnClickListener(v -> {
            String keyword = String.valueOf(etSearch.getText()).trim();

            if (TextUtils.isEmpty(keyword)) {
                adapter.setPlayers(repository.getAll());
                return;
            }

            List<Player> filtered = repository.filter(player ->
                    player.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                            player.getPosition().toLowerCase().contains(keyword.toLowerCase()) ||
                            player.getTeam().toLowerCase().contains(keyword.toLowerCase())
            );
            adapter.setPlayers(filtered);
        });

        btnSort.setOnClickListener(v -> {
            List<Player> sorted = repository.getAll().stream()
                    .sorted(Comparator.comparing(Player::getName))
                    .collect(Collectors.toList());
            adapter.setPlayers(sorted);
        });

        btnIterator.setOnClickListener(v -> {
            PlayerIterator iterator = new PlayerIterator(repository.getAll());
            List<Player> iteratedPlayers = new ArrayList<>();

            while (iterator.hasNext()) {
                iteratedPlayers.add(iterator.next());
            }

            adapter.setPlayers(iteratedPlayers);
            Toast.makeText(requireContext(), "Players shown using custom iterator", Toast.LENGTH_SHORT).show();
        });
    }
}