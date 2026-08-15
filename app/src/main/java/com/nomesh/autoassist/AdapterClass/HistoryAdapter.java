package com.nomesh.autoassist.AdapterClass;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nomesh.autoassist.ModelClass.AssistanceResponse;
import com.nomesh.autoassist.R;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private Context context;
    private List<AssistanceResponse> historyList;

    public HistoryAdapter(Context context, List<AssistanceResponse> historyList) {
        this.context = context;
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        AssistanceResponse req = historyList.get(position);
        
        // Defaults if null
        String provider = req.getProviderId() != null ? "Provider ID: " + req.getProviderId() : "Pending Assignment";
        holder.tvHistoryProviderName.setText(provider);
        holder.tvHistoryDate.setText("ID: #" + req.getId());
        holder.tvHistoryProblem.setText(req.getProblemType());
        holder.tvHistoryVehicle.setText("Lat: " + req.getLatitude()); // Simplification
        
        String status = req.getStatus() != null ? req.getStatus() : "PENDING";
        holder.tvHistoryStatus.setText(status);

        if (status.contains("COMPLETED")) {
            holder.tvHistoryStatus.setTextColor(Color.parseColor("#16A34A"));
            holder.vHistoryStatusColor.setBackgroundColor(Color.parseColor("#16A34A"));
            holder.tvHistoryCost.setText("$45.00"); // Mock cost
        } else if (status.contains("CANCELLED")) {
            holder.tvHistoryStatus.setTextColor(Color.parseColor("#76777D"));
            holder.vHistoryStatusColor.setBackgroundColor(Color.parseColor("#76777D"));
            holder.tvHistoryCost.setText("$0.00");
        } else {
            holder.tvHistoryStatus.setTextColor(Color.parseColor("#F59E0B"));
            holder.vHistoryStatusColor.setBackgroundColor(Color.parseColor("#F59E0B"));
            holder.tvHistoryCost.setText("TBD");
        }
    }

    @Override
    public int getItemCount() {
        return historyList != null ? historyList.size() : 0;
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        View vHistoryStatusColor;
        TextView tvHistoryProviderName, tvHistoryDate, tvHistoryStatus, tvHistoryProblem, tvHistoryVehicle, tvHistoryCost;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            vHistoryStatusColor = itemView.findViewById(R.id.vHistoryStatusColor);
            tvHistoryProviderName = itemView.findViewById(R.id.tvHistoryProviderName);
            tvHistoryDate = itemView.findViewById(R.id.tvHistoryDate);
            tvHistoryStatus = itemView.findViewById(R.id.tvHistoryStatus);
            tvHistoryProblem = itemView.findViewById(R.id.tvHistoryProblem);
            tvHistoryVehicle = itemView.findViewById(R.id.tvHistoryVehicle);
            tvHistoryCost = itemView.findViewById(R.id.tvHistoryCost);
        }
    }
}
