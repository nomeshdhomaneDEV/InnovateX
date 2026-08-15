package com.nomesh.autoassist.AdapterClass;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nomesh.autoassist.ActivityClass.ProviderDetailsActivity;
import com.nomesh.autoassist.ModelClass.Provider;
import com.nomesh.autoassist.R;

import java.util.List;

public class ProviderAdapter extends RecyclerView.Adapter<ProviderAdapter.ViewHolder> {

    private List<Provider> providerList;
    private Context context;

    public ProviderAdapter(Context context, List<Provider> providerList) {
        this.context = context;
        this.providerList = providerList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_provider, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Provider provider = providerList.get(position);
        holder.tvProviderName.setText(provider.getName());
        holder.tvRating.setText(String.valueOf(provider.getRating()));
        holder.tvDistance.setText(" • " + provider.getDistance() + " km away");
        holder.tvPrice.setText("$" + provider.getBasePrice());

        holder.btnViewDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProviderDetailsActivity.class);
            intent.putExtra("provider", provider);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return providerList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProviderName, tvRating, tvDistance, tvPrice;
        Button btnViewDetails;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProviderName = itemView.findViewById(R.id.tvProviderName);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvDistance = itemView.findViewById(R.id.tvDistance);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        }
    }
}
