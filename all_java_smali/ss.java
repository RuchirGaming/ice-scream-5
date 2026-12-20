package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ss implements rx.a {
    public final String f;

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ le a() {
        return rx.a.CC.$default$a(this);
    }

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ byte[] b() {
        return rx.a.CC.$default$b(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ss(String str) {
        this.f = str;
    }

    public String toString() {
        return this.f;
    }
}
