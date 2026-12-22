package com.example.childapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.childapp.R;

public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.VH> {
    private final String[] titles;
    private final String[] titlesBn;
    private final String[] descs;

    public OnboardingAdapter(String[] titles, String[] titlesBn, String[] descs) {
        this.titles = titles;
        this.titlesBn = titlesBn;
        this.descs = descs;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_onboarding_slide, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        h.tvTitle.setText(titles[pos]);
        h.tvTitleBn.setText(titlesBn[pos]);
        h.tvDesc.setText(descs[pos]);
    }

    @Override public int getItemCount() { return titles.length; }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvTitleBn, tvDesc;
        VH(@NonNull View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvSlideTitle);
            tvTitleBn = v.findViewById(R.id.tvSlideTitleBn);
            tvDesc = v.findViewById(R.id.tvSlideDesc);
        }
    }
}
