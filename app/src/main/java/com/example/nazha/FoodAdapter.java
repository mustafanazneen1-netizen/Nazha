package com.example.nazha;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    private List<Integer> foodImages;
    private List<String> foodNames;
    private List<String> foodRatings;   // Naya shamil hua
    private List<String> foodDetails;   // Naya shamil hua

    // Constructor updated
    public FoodAdapter(List<Integer> foodImages, List<String> foodNames, List<String> foodRatings, List<String> foodDetails) {
        this.foodImages = foodImages;
        this.foodNames = foodNames;
        this.foodRatings = foodRatings;
        this.foodDetails = foodDetails;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.food_item, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        holder.ivFoodImage.setImageResource(foodImages.get(position));
        holder.tvFoodName.setText(foodNames.get(position));
        holder.tvFoodRating.setText(foodRatings.get(position));
        holder.tvFoodDetails.setText(foodDetails.get(position));
    }

    @Override
    public int getItemCount() {
        return foodNames.size();
    }

    public static class FoodViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFoodImage;
        TextView tvFoodName;
        TextView tvFoodRating;
        TextView tvFoodDetails;

        public FoodViewHolder(@NonNull View view) {
            super(view);
            ivFoodImage = view.findViewById(R.id.ivFoodImage);
            tvFoodName = view.findViewById(R.id.tvFoodName);
            tvFoodRating = view.findViewById(R.id.tvFoodRating);
            tvFoodDetails = view.findViewById(R.id.tvFoodDetails);
        }
    }
}