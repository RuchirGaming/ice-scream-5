package com.inmobi.media;

/* JADX INFO: compiled from: RuleKey.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hv {
    private String a;
    private Class<?> b;

    public hv(String str, Class<?> cls) {
        this.a = str;
        this.b = cls;
    }

    public final int hashCode() {
        return this.a.hashCode() + this.b.getName().hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hv) {
            hv hvVar = (hv) obj;
            if (this.a.equals(hvVar.a) && this.b == hvVar.b) {
                return true;
            }
        }
        return false;
    }
}
