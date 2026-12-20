package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbhr extends zzbib {
    static final int zza;
    static final int zzb;
    private static final int zzc = Color.rgb(12, 174, 206);
    private static final int zzd;
    private final String zze;
    private final List<zzbhu> zzf = new ArrayList();
    private final List<zzbik> zzg = new ArrayList();
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;

    static {
        int iRgb = Color.rgb(204, 204, 204);
        zzd = iRgb;
        zza = iRgb;
        zzb = zzc;
    }

    public zzbhr(String str, List<zzbhu> list, Integer num, Integer num2, Integer num3, int i, int i2, boolean z) {
        this.zze = str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzbhu zzbhuVar = list.get(i3);
            this.zzf.add(zzbhuVar);
            this.zzg.add(zzbhuVar);
        }
        this.zzh = num != null ? num.intValue() : zza;
        this.zzi = num2 != null ? num2.intValue() : zzb;
        this.zzj = num3 != null ? num3.intValue() : 12;
        this.zzk = i;
        this.zzl = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final String zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final List<zzbik> zzc() {
        return this.zzg;
    }

    public final List<zzbhu> zzd() {
        return this.zzf;
    }

    public final int zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzi;
    }

    public final int zzg() {
        return this.zzj;
    }

    public final int zzh() {
        return this.zzk;
    }

    public final int zzi() {
        return this.zzl;
    }
}
