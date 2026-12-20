package com.yandex.mobile.ads.impl;

import android.os.Handler;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface tk {

    public interface b {
        void a(tk tkVar, lv lvVar);
    }

    tj a(a aVar, wb wbVar);

    void a(Handler handler, tl tlVar);

    void a(tj tjVar);

    void a(b bVar);

    void a(b bVar, wz wzVar);

    void a(tl tlVar);

    public static final class a {
        public final Object a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public a(Object obj) {
            this(obj, -1L);
        }

        public a(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public a(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public a(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        private a(Object obj, int i, int i2, long j, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }

        public final boolean a() {
            return this.b != -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((((((((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
        }
    }
}
