package com.example.appoinment.Repository;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.appoinment.Domine.CategoryModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainRepository {

    private final FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();

    public LiveData<List<CategoryModel>> loadCategory() {

        MutableLiveData<List<CategoryModel>> listData = new MutableLiveData<>();

        DatabaseReference ref = firebaseDatabase.getReference("Category");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                List<CategoryModel> lists = new ArrayList<>();

                for (DataSnapshot childSnapshot : snapshot.getChildren()) {
                    CategoryModel item = childSnapshot.getValue(CategoryModel.class);
                    if (item != null) {
                        lists.add(item);
                    }
                }

                // 🔴 ADD THIS LINE
                Log.d("CAT_TEST", "Category size = " + lists.size());

                listData.setValue(lists);
            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Optional: handle error
            }
        });

        return listData;
    }
}
