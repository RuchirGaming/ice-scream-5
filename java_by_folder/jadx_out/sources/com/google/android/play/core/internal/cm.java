package com.google.android.play.core.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class cm<T> implements co, ck {
    private static final Object a = new Object();
    private volatile co<T> b;
    private volatile Object c = a;

    private cm(co<T> coVar) {
        this.b = coVar;
    }

    public static <P extends co<T>, T> co<T> b(P p) {
        br.i(p);
        return p instanceof cm ? p : new cm(p);
    }

    public static <P extends co<T>, T> ck<T> c(P p) {
        if (p instanceof ck) {
            return (ck) p;
        }
        br.i(p);
        return new cm(p);
    }

    @Override // com.google.android.play.core.internal.co
    public final T a() {
        T tA = (T) this.c;
        if (tA == a) {
            synchronized (this) {
                tA = (T) this.c;
                if (tA == a) {
                    tA = this.b.a();
                    Object obj = this.c;
                    if (obj != a && !(obj instanceof cn) && obj != tA) {
                        String strValueOf = String.valueOf(obj);
                        String strValueOf2 = String.valueOf(tA);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 118 + String.valueOf(strValueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(strValueOf);
                        sb.append(" & ");
                        sb.append(strValueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.c = tA;
                    this.b = null;
                }
            }
        }
        return tA;
    }
}
