package com.inmobi.media;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;

/* JADX INFO: compiled from: ScrollableDeckFreeContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ew extends eo {
    private RecyclerView a;
    private boolean b;

    public ew(Context context) {
        super(context, (byte) 1);
        this.b = false;
    }

    @Override // com.inmobi.media.eo
    public final void a(bj bjVar, ep epVar, int i, int i2, eo.a aVar) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eu.a(bjVar.a(0), this);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
        } else {
            layoutParams.setMargins(20, 0, 20, 0);
        }
        layoutParams.gravity = i2;
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.a = recyclerView;
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.a.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        addView(this.a);
        this.a.setAdapter((NativeRecyclerViewAdapter) epVar);
    }
}
