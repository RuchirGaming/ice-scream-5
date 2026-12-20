package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzamn extends zzamp {
    public final long zza;
    public final List<zzamo> zzb;
    public final List<zzamn> zzc;

    public zzamn(int i, long j) {
        super(i);
        this.zza = j;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzamp
    public final String toString() {
        String strZzg = zzg(this.zzaR);
        String string = Arrays.toString(this.zzb.toArray());
        String string2 = Arrays.toString(this.zzc.toArray());
        int length = String.valueOf(strZzg).length();
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
        sb.append(strZzg);
        sb.append(" leaves: ");
        sb.append(string);
        sb.append(" containers: ");
        sb.append(string2);
        return sb.toString();
    }

    public final void zza(zzamo zzamoVar) {
        this.zzb.add(zzamoVar);
    }

    public final void zzb(zzamn zzamnVar) {
        this.zzc.add(zzamnVar);
    }

    public final zzamo zzc(int i) {
        int size = this.zzb.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzamo zzamoVar = this.zzb.get(i2);
            if (zzamoVar.zzaR == i) {
                return zzamoVar;
            }
        }
        return null;
    }

    public final zzamn zzd(int i) {
        int size = this.zzc.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzamn zzamnVar = this.zzc.get(i2);
            if (zzamnVar.zzaR == i) {
                return zzamnVar;
            }
        }
        return null;
    }
}
