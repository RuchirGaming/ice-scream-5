package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class kt implements ln {
    protected final lv.b a = new lv.b();

    protected interface b {
        void invokeListener(ln.a aVar);
    }

    public final boolean a() {
        return d() == 3 && f() && e() == 0;
    }

    public final long b() {
        lv lvVarO = o();
        return lvVarO.a() ? C.TIME_UNSET : kv.a(lvVarO.a(h(), this.a, 0L).m);
    }

    protected static final class a {
        public final ln.a a;
        private boolean b;

        public a(ln.a aVar) {
            this.a = aVar;
        }

        public final void a() {
            this.b = true;
        }

        public final void a(b bVar) {
            if (this.b) {
                return;
            }
            bVar.invokeListener(this.a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.a.equals(((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }
}
