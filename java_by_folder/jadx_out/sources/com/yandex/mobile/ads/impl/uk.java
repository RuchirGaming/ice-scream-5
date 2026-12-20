package com.yandex.mobile.ads.impl;

import android.text.Layout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class uk extends ty implements Comparable<uk> {
    public final int p;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(uk ukVar) {
        int i = ukVar.p;
        int i2 = this.p;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public uk(CharSequence charSequence, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
        super(charSequence, alignment, f, 0, i, f2, i2, -3.4028235E38f, z, i3);
        this.p = i4;
    }
}
