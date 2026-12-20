package com.yandex.mobile.ads;

import android.content.Context;
import com.yandex.mobile.ads.impl.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class c implements Serializable {
    private static final long serialVersionUID = -7571518881522543353L;
    private final ar a;

    protected c(int i, int i2, ar.a aVar) {
        this.a = new ar(i, i2, aVar);
    }

    public int getHeight() {
        return this.a.b();
    }

    public int getHeightInPixels(Context context) {
        return this.a.c(context);
    }

    public int getWidth() {
        return this.a.a();
    }

    public int getWidthInPixels(Context context) {
        return this.a.d(context);
    }

    public int getHeight(Context context) {
        return this.a.a(context);
    }

    public int getWidth(Context context) {
        return this.a.b(context);
    }

    final ar a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((c) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
