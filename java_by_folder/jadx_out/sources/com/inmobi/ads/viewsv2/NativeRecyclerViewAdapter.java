package com.inmobi.ads.viewsv2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.media.bj;
import com.inmobi.media.bl;
import com.inmobi.media.el;
import com.inmobi.media.ep;
import com.inmobi.media.eu;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeRecyclerViewAdapter extends RecyclerView.Adapter<a> implements ep {
    private static final String a = NativeRecyclerViewAdapter.class.getSimpleName();
    private bl b;
    private el c;
    private SparseArray<WeakReference<View>> d = new SparseArray<>();

    public NativeRecyclerViewAdapter(bl blVar, el elVar) {
        this.b = blVar;
        this.c = elVar;
    }

    class a extends RecyclerView.ViewHolder {
        private ViewGroup b;

        a(View view) {
            super(view);
            this.b = (ViewGroup) view;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(new FrameLayout(viewGroup.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(a aVar, int i) {
        View viewBuildScrollableView;
        bl blVar = this.b;
        bj bjVarA = blVar == null ? null : blVar.a(i);
        WeakReference<View> weakReference = this.d.get(i);
        if (bjVarA != null) {
            if (weakReference == null || (viewBuildScrollableView = weakReference.get()) == null) {
                viewBuildScrollableView = buildScrollableView(i, aVar.b, bjVarA);
            }
            if (viewBuildScrollableView != null) {
                if (i != getItemCount() - 1) {
                    aVar.b.setPadding(0, 0, 16, 0);
                }
                aVar.b.addView(viewBuildScrollableView);
                this.d.put(i, new WeakReference<>(viewBuildScrollableView));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(a aVar) {
        aVar.b.removeAllViews();
        super.onViewRecycled(aVar);
    }

    public ViewGroup buildScrollableView(int i, ViewGroup viewGroup, bj bjVar) {
        ViewGroup viewGroupA = this.c.a(viewGroup, bjVar);
        this.c.b(viewGroupA, bjVar);
        viewGroupA.setLayoutParams(eu.a(bjVar, viewGroup));
        return viewGroupA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        bl blVar = this.b;
        if (blVar == null) {
            return 0;
        }
        return blVar.c();
    }

    @Override // com.inmobi.media.ep
    public void destroy() {
        bl blVar = this.b;
        if (blVar != null) {
            blVar.h = null;
            blVar.f = null;
            this.b = null;
        }
        this.c = null;
    }
}
