package com.example.hmhospital;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder> {

    private List<Appointment> appointmentList;

    public AppointmentAdapter(List<Appointment> appointmentList) {
        this.appointmentList = appointmentList;
    }

    @NonNull
    @Override
    public AppointmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_appointment, parent, false);
        return new AppointmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentViewHolder holder, int position) {
        Appointment appt = appointmentList.get(position);

        holder.tvDoctor.setText("Dr. " + appt.getDoctor().getLastName());
        holder.tvStatus.setText(appt.getStatus());
        holder.tvToken.setText("Queue Token: #" + appt.getTokenNumber());

        // Clean up the Spring Boot Date string (removes the 'T')
        String cleanDate = appt.getAppointmentDate().replace("T", "  ");
        holder.tvDate.setText("🕒 " + cleanDate);
    }

    @Override
    public int getItemCount() {
        return appointmentList.size();
    }

    static class AppointmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvDoctor, tvStatus, tvDate, tvToken;

        public AppointmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDoctor = itemView.findViewById(R.id.tv_app_doctor);
            tvStatus = itemView.findViewById(R.id.tv_app_status);
            tvDate = itemView.findViewById(R.id.tv_app_date);
            tvToken = itemView.findViewById(R.id.tv_app_token);
        }
    }
}