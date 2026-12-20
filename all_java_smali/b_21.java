package com.yandex.mobile.ads.nativeads.template;

import android.content.Context;
import com.yandex.mobile.ads.impl.fo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class b {
    protected final float a;

    protected static float b(float f) {
        if (f < 0.01f) {
            return 0.01f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    protected abstract float a(float f);

    public abstract d a(Context context, int i, int i2, int i3);

    b(float f) {
        this.a = a(f);
    }

    static class d {
        private final int a;
        private final int b;

        public d(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                d dVar = (d) obj;
                if (this.a == dVar.a && this.b == dVar.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.a * 31) + this.b;
        }
    }

    static class a extends b {
        @Override // com.yandex.mobile.ads.nativeads.template.b
        protected final float a(float f) {
            if (f < 10.0f) {
                return 10.0f;
            }
            return f;
        }

        public a(float f) {
            super(f);
        }

        @Override // com.yandex.mobile.ads.nativeads.template.b
        public final d a(Context context, int i, int i2, int i3) {
            int iMin = Math.min(fo.a(context, this.a), i);
            return new d(iMin, Math.round(i3 * (iMin / i2)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.b$b, reason: collision with other inner class name */
    static class C0209b extends b {
        public C0209b(float f) {
            super(f);
        }

        @Override // com.yandex.mobile.ads.nativeads.template.b
        public final d a(Context context, int i, int i2, int i3) {
            int iRound = Math.round(i * this.a);
            return new d(iRound, Math.round(i3 * (iRound / i2)));
        }

        @Override // com.yandex.mobile.ads.nativeads.template.b
        protected final float a(float f) {
            return b(f);
        }
    }

    static class c extends b {
        public c(float f) {
            super(f);
        }

        @Override // com.yandex.mobile.ads.nativeads.template.b
        public final d a(Context context, int i, int i2, int i3) {
            int iA = fo.a(context, 140.0f);
            int iRound = Math.round(i * this.a);
            if (i2 > iRound) {
                i3 = Math.round(i3 / (i2 / iRound));
                i2 = iRound;
            }
            if (i3 > iA) {
                i2 = Math.round(i2 / (i3 / iA));
            } else {
                iA = i3;
            }
            return new d(i2, iA);
        }

        @Override // com.yandex.mobile.ads.nativeads.template.b
        protected final float a(float f) {
            return b(f);
        }
    }
}
