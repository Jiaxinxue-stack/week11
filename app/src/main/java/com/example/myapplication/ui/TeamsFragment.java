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
import com.example.myapplication.adapter.TeamAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.data.TeamRepository;
import com.example.myapplication.iterator.TeamIterator;
import com.example.myapplication.model.Team;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TeamsFragment extends Fragment {

    private TeamAdapter adapter;
    private TeamRepository repository;
    private List<Team> allTeams;

    public static TeamsFragment newInstance() {
        return new TeamsFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerTeams);
        TextInputEditText etSearch = view.findViewById(R.id.etSearchTeam);
        Button btnFilter = view.findViewById(R.id.btnFilterTeam);
        Button btnSort = view.findViewById(R.id.btnSortTeam);
        Button btnIterator = view.findViewById(R.id.btnIteratorTeam);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new TeamAdapter();
        recyclerView.setAdapter(adapter);

        DataProvider provider = new DataProvider();
        allTeams = provider.createSampleTeams();
        repository = new TeamRepository(allTeams);

        adapter.setTeams(allTeams);

        btnFilter.setOnClickListener(v -> {
            String keyword = String.valueOf(etSearch.getText()).trim();

            if (TextUtils.isEmpty(keyword)) {
                adapter.setTeams(repository.getAll());
                return;
            }

            List<Team> filtered = repository.filter(team ->
                    team.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                            team.getCountry().toLowerCase().contains(keyword.toLowerCase()) ||
                            team.getLeague().toLowerCase().contains(keyword.toLowerCase())
            );
            adapter.setTeams(filtered);
        });

        btnSort.setOnClickListener(v -> {
            List<Team> sorted = repository.getAll().stream()
                    .sorted(Comparator.comparing(Team::getName))
                    .collect(Collectors.toList());
            adapter.setTeams(sorted);
        });

        btnIterator.setOnClickListener(v -> {
            TeamIterator iterator = new TeamIterator(repository.getAll());
            List<Team> iteratedTeams = new ArrayList<>();

            while (iterator.hasNext()) {
                iteratedTeams.add(iterator.next());
            }

            adapter.setTeams(iteratedTeams);
            Toast.makeText(requireContext(), "Teams shown using custom iterator", Toast.LENGTH_SHORT).show();
        });
    }
}