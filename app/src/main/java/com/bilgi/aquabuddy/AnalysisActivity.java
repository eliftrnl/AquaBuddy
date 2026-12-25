package com.bilgi.aquabuddy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class AnalysisActivity extends AppCompatActivity {

    private EditText etWaterAmount;
    private ArrayList<SuKaydi> suListesi;
    private WaterAdapter adapter;
    private DatabaseReference mDatabase;

    private ProgressBar waterProgressBar;
    private TextView tvDailyGoal;
    private int dailyGoal = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analysis);

        // Records belong to a user, so this screen requires a signed-in user
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        // 1. Firebase and View Binding (WaterRecords/{uid}/{yyyy-MM-dd})
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        mDatabase = FirebaseDatabase.getInstance("https://aquabuddy-7c1df-default-rtdb.europe-west1.firebasedatabase.app")
                .getReference("WaterRecords")
                .child(user.getUid())
                .child(today);

        etWaterAmount = findViewById(R.id.etWaterAmount);
        Button btnAddWater = findViewById(R.id.btnAddWater);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewWater);
        TextView tvUserEmail = findViewById(R.id.tvUserEmail);
        Button btnLogout = findViewById(R.id.btnLogout);
        waterProgressBar = findViewById(R.id.waterProgressBar);
        tvDailyGoal = findViewById(R.id.tvDailyGoal);

        // 2. User Info and Logout
        tvUserEmail.setText("Account: " + user.getEmail());

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(AnalysisActivity.this, MainActivity.class));
            finish();
        });

        // 3. RecyclerView Configuration
        suListesi = new ArrayList<>();
        adapter = new WaterAdapter(suListesi);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 4. Listen to Data Changes & Update Progress Bar
        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                suListesi.clear();
                int totalAmount = 0;

                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    SuKaydi record = postSnapshot.getValue(SuKaydi.class);
                    if (record != null) {
                        suListesi.add(record);
                        try {
                            totalAmount += Integer.parseInt(record.getMiktar());
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
                adapter.notifyDataSetChanged();
                updateProgress(totalAmount);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(AnalysisActivity.this, "Sync Error", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Add Record Logic
        btnAddWater.setOnClickListener(v -> {
            String amount = etWaterAmount.getText().toString().trim();
            if (!amount.isEmpty()) {
                SuKaydi newRecord = new SuKaydi(amount);
                mDatabase.push().setValue(newRecord).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        etWaterAmount.setText("");
                        // Close Keyboard
                        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        if (imm != null) imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                        Toast.makeText(AnalysisActivity.this, "Record Saved! ✅", Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(this, "Enter an amount!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProgress(int currentAmount) {
        waterProgressBar.setProgress(currentAmount);
        if (currentAmount >= dailyGoal) {
            tvDailyGoal.setText("Goal Achieved! 🎉 (" + currentAmount + " / " + dailyGoal + " ml)");
        } else {
            tvDailyGoal.setText("Daily Goal: " + currentAmount + " / " + dailyGoal + " ml");
        }
    }

    // --- UPDATED ADAPTER: Using item_water.xml (CardView) ---
    private class WaterAdapter extends RecyclerView.Adapter<WaterAdapter.ViewHolder> {
        private ArrayList<SuKaydi> localDataSet;

        public WaterAdapter(ArrayList<SuKaydi> dataSet) {
            localDataSet = dataSet;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // UPDATED: Using our custom card layout
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_water, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            // UPDATED: Binding data to tvAmountText from item_water.xml
            holder.tvAmountText.setText(localDataSet.get(position).getMiktar() + " ml consumed");
        }

        @Override
        public int getItemCount() {
            return localDataSet.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView tvAmountText;
            public ViewHolder(View view) {
                super(view);
                // UPDATED: Finding the correct ID from our custom layout
                tvAmountText = view.findViewById(R.id.tvAmountText);
            }
        }
    }
}