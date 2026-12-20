package com.my.target;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface gn {

    public interface a {
        void b(int i, Context context);

        void b(View view, int i);

        void b(int[] iArr, Context context);
    }

    void dispose();

    Parcelable getState();

    int[] getVisibleCardNumbers();

    void restoreState(Parcelable parcelable);

    void setPromoCardSliderListener(a aVar);
}
