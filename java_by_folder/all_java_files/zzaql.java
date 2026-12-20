package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaql extends zzaqk {
    public final Map<String, List<String>> zzb;

    public zzaql(int i, Map<String, List<String>> map, zzaqg zzaqgVar) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("Response code: ");
        sb.append(i);
        super(sb.toString(), zzaqgVar, 1);
        this.zzb = map;
    }
}
