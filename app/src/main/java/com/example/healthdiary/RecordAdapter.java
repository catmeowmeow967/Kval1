package com.example.healthdiary;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.ViewHolder> {

    private List<Record> recordList;

    public RecordAdapter(List<Record> recordList) {
        this.recordList = recordList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Record record = recordList.get(position);
        holder.tvDate.setText(record.getDate());
        holder.tvPressure.setText(record.getSystolic() + "/" + record.getDiastolic());
        holder.tvPulse.setText(record.getPulse() + " уд/мин");
        holder.tvSugar.setText(record.getSugar() + " ммоль/л");
        holder.tvFeeling.setText(record.getFeeling());

        if (!TextUtils.isEmpty(record.getNote())) {
            holder.tvNote.setText(record.getNote());
            holder.tvNote.setVisibility(View.VISIBLE);
        } else {
            holder.tvNote.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return recordList.size();
    }

    public void addRecord(Record record) {
        recordList.add(0, record);
        notifyItemInserted(0);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvPressure, tvPulse, tvSugar, tvFeeling, tvNote;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvPressure = itemView.findViewById(R.id.tvPressure);
            tvPulse = itemView.findViewById(R.id.tvPulse);
            tvSugar = itemView.findViewById(R.id.tvSugar);
            tvFeeling = itemView.findViewById(R.id.tvFeeling);
            tvNote = itemView.findViewById(R.id.tvNote);
        }
    }
}