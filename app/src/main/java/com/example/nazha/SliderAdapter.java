package com.example.nazha;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.SliderViewHolder> {

    private List<Integer> imagesList;

    public SliderAdapter(List<Integer> imagesList) {
        this.imagesList = imagesList;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.slider_item, parent, false);
        return new SliderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
        holder.imageView.setImageResource(imagesList.get(position));

        holder.btnOrderNow.setOnClickListener(v ->
                Toast.makeText(holder.itemView.getContext(), "Position " + position + " Clicked!", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return imagesList.size();
    }

    public static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        Button btnOrderNow;

        public SliderViewHolder(@NonNull View view) {
            super(view);
            imageView = view.findViewById(R.id.ivBannerImage);
            btnOrderNow = view.findViewById(R.id.btnOrderNow);
        }
    }
}
