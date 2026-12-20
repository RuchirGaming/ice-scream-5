package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzmg extends Exception {
    public zzmg(zzmf zzmfVar) {
        String strValueOf = String.valueOf(zzmfVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 18);
        sb.append("Unhandled format: ");
        sb.append(strValueOf);
        super(sb.toString());
    }
}
