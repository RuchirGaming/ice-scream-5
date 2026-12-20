package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1493fw {
    public final int a;
    public final String b;
    private final int c = a();

    public C1493fw(int i, String str) {
        this.a = i;
        this.b = str;
    }

    private int a() {
        return (this.a * 31) + this.b.length();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1493fw.class != obj.getClass()) {
            return false;
        }
        C1493fw c1493fw = (C1493fw) obj;
        if (this.a != c1493fw.a) {
            return false;
        }
        return this.b.equals(c1493fw.b);
    }

    public int hashCode() {
        return this.c;
    }
}
