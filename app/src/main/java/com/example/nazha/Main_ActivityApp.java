package com.example.nazha;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager; // 🆕 NAYA: RecyclerView ke liye zaroori import
import androidx.recyclerview.widget.RecyclerView;      // 🆕 NAYA: RecyclerView ke liye zaroori import
import androidx.viewpager2.widget.ViewPager2;

public class Main_ActivityApp extends AppCompatActivity {

    private ViewPager2 vpImageSlider;
    private Handler sliderHandler = new Handler();
    private List<Integer> images;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.app_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ==========================================
        // 1. IMAGE BANNER SLIDER SYSTEM
        // ==========================================
        vpImageSlider = findViewById(R.id.vpImageSlider);

        images = new ArrayList<>();
        images.add(R.drawable.lolavie_banner1);
        images.add(R.drawable.lolavie_banner2);
        images.add(R.drawable.lolavie_banner3);

        SliderAdapter adapter = new SliderAdapter(images);
        vpImageSlider.setAdapter(adapter);

        vpImageSlider.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                sliderHandler.removeCallbacks(sliderRunnable);
                sliderHandler.postDelayed(sliderRunnable, 20000); // 3 second baad automatic slide
            }
        });

        // ==========================================
        // 2. ARROWS CLICK LISTENERS (🆕 NEW SECTION)
        // ==========================================
        ImageView btnQuickAffordableArrow = findViewById(R.id.btnQuickAffordableArrow);
        btnQuickAffordableArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Main_ActivityApp.this, "Quick and Affordable screen coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        ImageView btnHealthyOptionsArrow = findViewById(R.id.btnHealthyOptionsArrow);
        btnHealthyOptionsArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Main_ActivityApp.this, "Healthy Options screen coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // ==========================================
        // 3. QUICK & AFFORDABLE HORIZONTAL LIST (🆕 NEW SECTION)
        // ==========================================
        RecyclerView rvQuickAffordable = findViewById(R.id.rvQuickAffordable);
        rvQuickAffordable.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        List<Integer> quickImages = new ArrayList<>();
        quickImages.add(R.drawable.mcdonalds);
        quickImages.add(R.drawable.subway);

        List<String> quickNames = new ArrayList<>();
        quickNames.add("McDonald's®");
        quickNames.add("Subway®");

        List<String> quickRatings = new ArrayList<>();
        quickRatings.add("4.5 ★");
        quickRatings.add("4.3 ★");

        List<String> quickDetails = new ArrayList<>();
        quickDetails.add("$0.49 Delivery Fee • 15–25 min");
        quickDetails.add("$1.99 Delivery Fee • 20–30 min");

        FoodAdapter quickAdapter = new FoodAdapter(quickImages, quickNames, quickRatings, quickDetails);
        rvQuickAffordable.setAdapter(quickAdapter);

        // ==========================================
        // 4. HEALTHY OPTIONS HORIZONTAL LIST (🆕 NEW SECTION)
        // ==========================================
        RecyclerView rvHealthyOptions = findViewById(R.id.rvHealthyOptions);
        rvHealthyOptions.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        List<Integer> healthyImages = new ArrayList<>();
        healthyImages.add(R.drawable.salad_bar);
        healthyImages.add(R.drawable.fresh_juice);

        List<String> healthyNames = new ArrayList<>();
        healthyNames.add("Salad Central");
        healthyNames.add("Juice Corner");

        List<String> healthyRatings = new ArrayList<>();
        healthyRatings.add("4.8 ★");
        healthyRatings.add("4.6 ★");

        List<String> healthyDetails = new ArrayList<>();
        healthyDetails.add("$0 Delivery Fee • 10–20 min");
        healthyDetails.add("$0 Delivery Fee • 15–25 min");

        FoodAdapter healthyAdapter = new FoodAdapter(healthyImages, healthyNames, healthyRatings, healthyDetails);
        rvHealthyOptions.setAdapter(healthyAdapter);
    }

    private Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (vpImageSlider != null && images != null && images.size() > 0) {
                int currentItem = vpImageSlider.getCurrentItem();
                int totalItems = images.size();

                if (currentItem >= totalItems - 1) {
                    vpImageSlider.setCurrentItem(0, true);
                } else {
                    vpImageSlider.setCurrentItem(currentItem + 1, true);
                }
            }
        }
    };

    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        sliderHandler.removeCallbacks(sliderRunnable);
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }
}