package com.inmobi.media;

import android.util.Base64;

/* JADX INFO: compiled from: BidManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class co {
    private static final String c = co.class.getSimpleName();
    public final byte[] b = hg.a();
    public byte[] a = hg.a(16);
    private final byte[] d = hg.a(8);

    public final String a(String str, String str2) {
        try {
            byte[] bArrA = hg.a(this.b);
            return new String(Base64.encode(hg.a(hg.a(hg.a(bArrA, hg.a(this.d)), hg.a(this.a)), str2, str), 8));
        } catch (Exception unused) {
            return null;
        }
    }
}
