package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1590jm {
    public final C1563im a;
    public final Na b;
    public final String c;

    public C1590jm() {
        this(null, Na.UNKNOWN, "identifier info has never been updated");
    }

    public boolean a() {
        C1563im c1563im = this.a;
        return (c1563im == null || TextUtils.isEmpty(c1563im.b)) ? false : true;
    }

    public String toString() {
        return "AdTrackingInfoResult{mAdTrackingInfo=" + this.a + ", mStatus=" + this.b + ", mErrorExplanation='" + this.c + "'}";
    }

    public C1590jm(C1563im c1563im, Na na, String str) {
        this.a = c1563im;
        this.b = na;
        this.c = str;
    }
}
