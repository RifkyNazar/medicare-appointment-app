package com.example.appoinment;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.appoinment.ViewModel.MainViewModel;
import com.example.appoinment.adapter.CategoryAdapter;
import com.example.appoinment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        iniCategory();
    }

    private void iniCategory() {
        binding.progressBarCat.setVisibility(View.VISIBLE);

        viewModel.loadCategory().observe(this, categoryModels -> {

            CategoryAdapter adapter = new CategoryAdapter(categoryModels);

            binding.CatView.setHasFixedSize(true);
            binding.CatView.setLayoutManager(
                    new LinearLayoutManager(
                            MainActivity.this,
                            LinearLayoutManager.HORIZONTAL,
                            false
                    )
            );
            binding.CatView.setAdapter(adapter);
            adapter.notifyDataSetChanged();

            binding.progressBarCat.setVisibility(View.GONE);
        });
    }

}
