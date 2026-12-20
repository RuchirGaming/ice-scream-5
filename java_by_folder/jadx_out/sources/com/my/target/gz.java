package com.my.target;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class gz extends LinearLayoutManager {
    private final int jG;
    private int mg;
    private a mh;
    private int mi;
    private int mj;
    private int mk;
    private int ml;

    public interface a {
        void ej();
    }

    gz(Context context) {
        super(context, 0, false);
        this.jG = io.ae(context).L(4);
    }

    public void E(int i) {
        this.mg = i;
    }

    public void a(a aVar) {
        this.mh = aVar;
    }

    public boolean f(View view) {
        int iFindFirstCompletelyVisibleItemPosition = findFirstCompletelyVisibleItemPosition();
        int position = getPosition(view);
        return iFindFirstCompletelyVisibleItemPosition <= position && position <= findLastCompletelyVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i, int i2) {
        int i3;
        int height = getHeight();
        int width = getWidth();
        if (height != this.ml || width != this.mk || this.mi <= 0 || this.mj <= 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
            float width2 = getWidth() / view.getMeasuredWidth();
            if (width2 > 1.0f) {
                double d = width;
                double dFloor = Math.floor(width2) + 0.5d;
                Double.isNaN(d);
                i3 = (int) (d / dFloor);
            } else {
                i3 = (int) (width / 1.5f);
            }
            this.mi = i3;
            this.mj = height;
            this.mk = width;
            this.ml = height;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (view != getChildAt(0)) {
            layoutParams.leftMargin = io.c(this.mg / 2, view.getContext());
        }
        if (view != getChildAt(getChildCount())) {
            layoutParams.rightMargin = io.c(this.mg / 2, view.getContext());
        }
        int childMeasureSpec = getChildMeasureSpec(width, getWidthMode(), 0, this.mi, canScrollHorizontally());
        int heightMode = getHeightMode();
        int i4 = this.jG;
        view.measure(childMeasureSpec, getChildMeasureSpec(height, heightMode, i4, height - (i4 * 2), canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        a aVar = this.mh;
        if (aVar != null) {
            aVar.ej();
        }
    }
}
