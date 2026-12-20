package com.my.target;

import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hd extends RecyclerView {
    private a mI;

    public interface a {
        void ep();
    }

    public hd(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        a aVar;
        super.onScrollStateChanged(i);
        if ((i != 0) || (aVar = this.mI) == null) {
            return;
        }
        aVar.ep();
    }

    public void setMoveStopListener(a aVar) {
        this.mI = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2) {
        super.smoothScrollBy(i, i2, new AccelerateDecelerateInterpolator());
    }
}
