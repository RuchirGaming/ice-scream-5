package com.inmobi.media;

import com.google.common.base.Ascii;

/* JADX INFO: compiled from: RawAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bb {
    final byte a;
    final String b;

    public bb(byte b, String str) {
        this.a = b;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        return this.a == bbVar.a && this.b.equals(bbVar.b);
    }

    public final int hashCode() {
        return (this.a * Ascii.US) + this.b.hashCode();
    }
}
