package com.my.target;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hp extends RecyclerView.Adapter<hs> {
    private final List<ek> oO;
    private final he oP;

    public hp(List<ek> list, he heVar) {
        this.oO = list;
        this.oP = heVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(hs hsVar) {
        hsVar.eA();
        super.onViewRecycled(hsVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(hs hsVar, int i) {
        hsVar.a(this.oO.get(i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean onFailedToRecycleView(hs hsVar) {
        hsVar.eA();
        return super.onFailedToRecycleView(hsVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public hs onCreateViewHolder(ViewGroup viewGroup, int i) {
        hq hqVarEt = this.oP.et();
        hqVarEt.ev().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new hs(hqVarEt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.oO.size();
    }
}
