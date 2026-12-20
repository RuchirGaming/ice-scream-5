package com.yandex.metrica.impl.ob;

import android.util.Pair;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1658m {
    private Tx a;
    private long b;
    private boolean c;
    private final Zy d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m$a */
    public static final class a {
        public final String a;
        public final long b;

        public a(String str, long j) {
            this.a = str;
            this.b = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b != aVar.b) {
                return false;
            }
            String str = this.a;
            String str2 = aVar.a;
            if (str != null) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = str != null ? str.hashCode() : 0;
            long j = this.b;
            return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
        }
    }

    public C1658m(String str, long j, Wx wx) {
        this(str, j, new Zy(wx, "[App Environment]"));
    }

    public synchronized void a(Pair<String, String> pair) {
        if (this.d.a(this.a, (String) pair.first, (String) pair.second)) {
            this.c = true;
        }
    }

    public synchronized void b() {
        this.a = new Tx();
    }

    public synchronized String toString() {
        return "Map size " + this.a.size() + ". Is changed " + this.c + ". Current revision " + this.b;
    }

    C1658m(String str, long j, Zy zy) {
        this.b = j;
        try {
            this.a = new Tx(str);
        } catch (Throwable unused) {
            this.a = new Tx();
        }
        this.d = zy;
    }

    public synchronized a a() {
        if (this.c) {
            this.b++;
            this.c = false;
        }
        return new a(Lx.b(this.a), this.b);
    }
}
