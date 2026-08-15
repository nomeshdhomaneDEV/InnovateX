package com.nomesh.autoassist.AdapterClass;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.nomesh.autoassist.ApiClass.ApiClient;
import com.nomesh.autoassist.ApiClass.ApiConstants;
import com.nomesh.autoassist.ModelClass.Vehicle;
import com.nomesh.autoassist.R;

import java.util.List;

import cz.msebera.android.httpclient.Header;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder> {

    private Context context;
    private List<Vehicle> vehicleList;
    private Runnable onVehicleDeleted;

    public VehicleAdapter(Context context, List<Vehicle> vehicleList, Runnable onVehicleDeleted) {
        this.context = context;
        this.vehicleList = vehicleList;
        this.onVehicleDeleted = onVehicleDeleted;
    }

    @NonNull
    @Override
    public VehicleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_vehicle, parent, false);
        return new VehicleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehicleViewHolder holder, int position) {
        Vehicle vehicle = vehicleList.get(position);
        holder.tvVehicleName.setText(vehicle.getBrand() + " " + vehicle.getModel());
        holder.tvVehicleReg.setText(vehicle.getVehicleNumber());
        holder.tvVehicleFuel.setText(vehicle.getFuelType());

        holder.btnDeleteVehicle.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                .setTitle("Delete Vehicle")
                .setMessage("Are you sure you want to delete this vehicle?")
                .setPositiveButton("Yes", (dialog, which) -> deleteVehicle(vehicle.getId(), position))
                .setNegativeButton("No", null)
                .show();
        });
    }

    private void deleteVehicle(Long vehicleId, int position) {
        String url = ApiConstants.BASE_URL + "/vehicles/" + vehicleId;
        ApiClient.delete(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(context, "Vehicle deleted", Toast.LENGTH_SHORT).show();
                vehicleList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, vehicleList.size());
                if (onVehicleDeleted != null) {
                    onVehicleDeleted.run();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(context, "Failed to delete vehicle", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return vehicleList != null ? vehicleList.size() : 0;
    }

    static class VehicleViewHolder extends RecyclerView.ViewHolder {
        TextView tvVehicleName, tvVehicleReg, tvVehicleFuel;
        ImageView btnDeleteVehicle;

        public VehicleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvVehicleName = itemView.findViewById(R.id.tvVehicleName);
            tvVehicleReg = itemView.findViewById(R.id.tvVehicleReg);
            tvVehicleFuel = itemView.findViewById(R.id.tvVehicleFuel);
            btnDeleteVehicle = itemView.findViewById(R.id.btnDeleteVehicle);
        }
    }
}
