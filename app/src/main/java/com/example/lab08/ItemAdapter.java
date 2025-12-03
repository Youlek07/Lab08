package com.example.lab08;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private List<Animal> animalList;
    private Context context;

    public ItemAdapter(List<Animal> animalList, Context context) {
        this.animalList = animalList;
        this.context = context;
    }

    @Override
    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ItemViewHolder holder, int position) {
        Animal animal = animalList.get(position);
        holder.textView.setText(animal.getName());
        holder.imageView.setImageResource(animal.getImageResource());
    }

    @Override
    public int getItemCount() {
        return animalList.size();
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView imageView;

        public ItemViewHolder(View itemView) {
            super(itemView);

            textView = itemView.findViewById(R.id.textAnimalName);
            imageView = itemView.findViewById(R.id.imageAnimal);

            itemView.setOnClickListener(v -> {
                Animal animal = animalList.get(getAdapterPosition());
                animal.makeSound(context);
            });
        }
    }
}
