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
import com.example.myapplication.adapter.MatchAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.data.MatchRepository;
import com.example.myapplication.iterator.MatchIterator;
import com.example.myapplication.model.Match;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MatchesFragment extends Fragment {

    private MatchAdapter adapter;
    private MatchRepository repository;
    private List<Match> allMatches;

    public static MatchesFragment newInstance() {
        return new MatchesFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerMatches);
        TextInputEditText etSearch = view.findViewById(R.id.etSearchMatch);
        Button btnFilter = view.findViewById(R.id.btnFilterMatch);
        Button btnSort = view.findViewById(R.id.btnSortMatch);
        Button btnIterator = view.findViewById(R.id.btnIteratorMatch);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new MatchAdapter();
        recyclerView.setAdapter(adapter);

        DataProvider provider = new DataProvider();
        allMatches = provider.createSampleMatches();
        repository = new MatchRepository(allMatches);

        adapter.setMatches(allMatches);

        btnFilter.setOnClickListener(v -> {
            String keyword = String.valueOf(etSearch.getText()).trim();

            if (TextUtils.isEmpty(keyword)) {
                adapter.setMatches(repository.getAll());
                return;
            }

            List<Match> filtered = repository.filter(match ->
                    match.getHomeTeam().toLowerCase().contains(keyword.toLowerCase()) ||
                            match.getAwayTeam().toLowerCase().contains(keyword.toLowerCase()) ||
                            match.getScore().toLowerCase().contains(keyword.toLowerCase())
            );
            adapter.setMatches(filtered);
        });

        btnSort.setOnClickListener(v -> {
            List<Match> sorted = repository.getAll().stream()
                    .sorted(Comparator.comparing(Match::getName))
                    .collect(Collectors.toList());
            adapter.setMatches(sorted);
        });

        btnIterator.setOnClickListener(v -> {
            MatchIterator iterator = new MatchIterator(repository.getAll());
            List<Match> iteratedMatches = new ArrayList<>();

            while (iterator.hasNext()) {
                iteratedMatches.add(iterator.next());
            }

            adapter.setMatches(iteratedMatches);
            Toast.makeText(requireContext(), "Matches shown using custom iterator", Toast.LENGTH_SHORT).show();
        });
    }
}