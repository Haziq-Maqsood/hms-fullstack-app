package com.example.hmhospital;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private List<Doctor> doctorList;

    // The Constructor: We pass the list of doctors from the database into this adapter
    public DoctorAdapter(List<Doctor> doctorList) {
        this.doctorList = doctorList;
    }

    // Step 1: Inflate (draw) the empty item_doctor.xml card
    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    // Step 2: Fill the empty card with the actual doctor's data!
    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        Doctor doctor = doctorList.get(position);

        holder.tvName.setText("Dr. " + doctor.getFirstName() + " " + doctor.getLastName());
        holder.tvSpec.setText(doctor.getSpecialization());
        holder.tvFee.setText("Fee: Rs. " + doctor.getConsultationFee());
    }

    // Step 3: Tell the RecyclerView exactly how many cards to draw
    @Override
    public int getItemCount() {
        return doctorList.size();
    }

    // The ViewHolder: This grabs the XML IDs so we don't have to look them up 100 times
    static class DoctorViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSpec, tvFee;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_doc_name);
            tvSpec = itemView.findViewById(R.id.tv_doc_spec);
            tvFee = itemView.findViewById(R.id.tv_doc_fee);
        }
    }
}