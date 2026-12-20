package com.yandex.mobile.ads.impl;

import android.media.AudioAttributes;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class mc {
    public static final mc a = new a().a();
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    private AudioAttributes f;

    /* synthetic */ mc(int i, int i2, int i3, int i4, byte b) {
        this(i, i2, i3, i4);
    }

    public static final class a {
        private int a = 0;
        private int b = 0;
        private int c = 1;
        private int d = 1;

        public final mc a() {
            return new mc(this.a, this.b, this.c, this.d, (byte) 0);
        }
    }

    private mc(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final AudioAttributes a() {
        if (this.f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.b).setFlags(this.c).setUsage(this.d);
            if (yw.a >= 29) {
                usage.setAllowedCapturePolicy(this.e);
            }
            this.f = usage.build();
        }
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            mc mcVar = (mc) obj;
            if (this.b == mcVar.b && this.c == mcVar.c && this.d == mcVar.d && this.e == mcVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }
}
