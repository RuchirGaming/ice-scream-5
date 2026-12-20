package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzav {
    long zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final List<zzu> zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    zzav(String str, zzl zzlVar) {
        String str2 = zzlVar.zzb;
        long j = zzlVar.zzc;
        long j2 = zzlVar.zzd;
        long j3 = zzlVar.zze;
        long j4 = zzlVar.zzf;
        List arrayList = zzlVar.zzh;
        if (arrayList == null) {
            Map<String, String> map = zzlVar.zzg;
            arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new zzu(entry.getKey(), entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }

    static zzav zza(zzaw zzawVar) throws IOException {
        if (zzay.zzi(zzawVar) != 538247942) {
            throw new IOException();
        }
        String strZzm = zzay.zzm(zzawVar);
        String strZzm2 = zzay.zzm(zzawVar);
        long jZzk = zzay.zzk(zzawVar);
        long jZzk2 = zzay.zzk(zzawVar);
        long jZzk3 = zzay.zzk(zzawVar);
        long jZzk4 = zzay.zzk(zzawVar);
        int iZzi = zzay.zzi(zzawVar);
        if (iZzi < 0) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("readHeaderList size=");
            sb.append(iZzi);
            throw new IOException(sb.toString());
        }
        List listEmptyList = iZzi == 0 ? Collections.emptyList() : new ArrayList();
        for (int i = 0; i < iZzi; i++) {
            listEmptyList.add(new zzu(zzay.zzm(zzawVar).intern(), zzay.zzm(zzawVar).intern()));
        }
        return new zzav(strZzm, strZzm2, jZzk, jZzk2, jZzk3, jZzk4, listEmptyList);
    }

    private zzav(String str, String str2, long j, long j2, long j3, long j4, List<zzu> list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j;
        this.zze = j2;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = list;
    }
}
