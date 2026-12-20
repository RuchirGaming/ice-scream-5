package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaez extends zzaey {
    public final String zzb;
    public final Map<String, List<String>> zzc;
    public final byte[] zzd;

    public zzaez(int i, String str, Map<String, List<String>> map, zzaej zzaejVar, byte[] bArr) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("Response code: ");
        sb.append(i);
        super(sb.toString(), zzaejVar, 1);
        this.zzb = str;
        this.zzc = map;
        this.zzd = bArr;
    }
}
