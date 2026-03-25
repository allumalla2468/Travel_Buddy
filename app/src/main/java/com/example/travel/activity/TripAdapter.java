package com.example.travel.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.model.Trip;

import java.util.ArrayList;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private Context context;
    private List<Trip> tripList;

    public TripAdapter(Context context, List<Trip> tripList) {
        this.context = context;
        this.tripList = tripList;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        holder.tripName.setText(trip.getTripName());
//        holder.origin.setText(trip.getOrigin());
//        holder.destination.setText(trip.getDestination());

        // Display first image if available
        DatabaseHelper databaseHelper = new DatabaseHelper(context);
        ArrayList<Bitmap> images = databaseHelper.getTripImages(trip.getTripId());
        if (!images.isEmpty()) {
            Bitmap firstImage = images.get(0);
            holder.tripImage.setImageBitmap(firstImage);

        } else {
            holder.tripImage.setImageResource(R.drawable.splash_background); // Placeholder if no images
        }


        holder.trip_details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, Preview_Activity.class);
                intent.putExtra("trip", trip);
                context.startActivity(intent);
            }
        });

        holder.heart_icon_ladakh.setOnClickListener(new View.OnClickListener() {
            private boolean isHeartActive = false;

            @Override
            public void onClick(View v) {
                if (isHeartActive) {
                    holder.heart_icon_ladakh.setImageResource(R.drawable.heart_inactive);
                } else {
                    holder.heart_icon_ladakh.setImageResource(R.drawable.heart_active);
                }
                isHeartActive = !isHeartActive;
            }
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {

        TextView tripName, origin, destination;
        ImageView tripImage;
        ImageView heart_icon_ladakh;
        FrameLayout trip_details;

        TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tripName = itemView.findViewById(R.id.trip1);
//            origin = itemView.findViewById(R.id.origin);
//            destination = itemView.findViewById(R.id.destination);
            tripImage = itemView.findViewById(R.id.img1);
            heart_icon_ladakh = itemView.findViewById(R.id.heart_icon_ladakh);
            trip_details = itemView.findViewById(R.id.trip_details);
        }
    }
}
