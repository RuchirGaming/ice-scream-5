package com.my.target;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ht extends LinearLayoutManager {
    private a oV;

    interface a {
        void eB();
    }

    ht(Context context) {
        super(context, 0, false);
    }

    void a(a aVar) {
        this.oV = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i, int i2) {
        int iC = io.c(10, view.getContext());
        if (getPosition(view) > 0) {
            ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin = iC;
            ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(((int) (getWidth() * 0.7f)) - iC, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight > getHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(((int) (getWidth() * (((getHeight() - (iC * 2)) * 0.7f) / measuredHeight))) - iC, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        a aVar = this.oV;
        if (aVar != null) {
            aVar.eB();
        }
    }
}
