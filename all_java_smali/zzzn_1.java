package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzzn implements zzabb {
    private final zzpx zza;
    private zzpr zzb;
    private zzps zzc;

    public zzzn(zzpx zzpxVar) {
        this.zza = zzpxVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zza(zzaec zzaecVar, Uri uri, Map<String, List<String>> map, long j, long j2, zzpu zzpuVar) throws IOException {
        zzpo zzpoVar = new zzpo(zzaecVar, j, j2);
        this.zzc = zzpoVar;
        if (this.zzb != null) {
            return;
        }
        zzpr[] zzprVarArrZza = this.zza.zza(uri, map);
        int length = zzprVarArrZza.length;
        if (length == 1) {
            this.zzb = zzprVarArrZza[0];
        } else {
            for (int i = 0; i < length; i++) {
                zzpr zzprVar = zzprVarArrZza[i];
                try {
                    if (zzprVar.zzd(zzpoVar)) {
                        this.zzb = zzprVar;
                        zzafs.zzd(zzprVar != null || zzpoVar.zzn() == j);
                        zzpoVar.zzl();
                        break;
                    } else {
                        boolean z = this.zzb != null || zzpoVar.zzn() == j;
                        zzafs.zzd(z);
                        zzpoVar.zzl();
                    }
                } catch (EOFException unused) {
                    if (this.zzb != null || zzpoVar.zzn() == j) {
                    }
                } catch (Throwable th) {
                    zzafs.zzd(this.zzb != null || zzpoVar.zzn() == j);
                    zzpoVar.zzl();
                    throw th;
                }
                zzafs.zzd(z);
                zzpoVar.zzl();
            }
            if (this.zzb == null) {
                String strZzL = zzaht.zzL(zzprVarArrZza);
                StringBuilder sb = new StringBuilder(String.valueOf(strZzL).length() + 58);
                sb.append("None of the available extractors (");
                sb.append(strZzL);
                sb.append(") could read the stream.");
                throw new zzaci(sb.toString(), uri);
            }
        }
        this.zzb.zze(zzpuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzb() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzc() {
        zzpr zzprVar = this.zzb;
        if (zzprVar instanceof zzsj) {
            ((zzsj) zzprVar).zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final long zzd() {
        zzps zzpsVar = this.zzc;
        if (zzpsVar != null) {
            return zzpsVar.zzn();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zze(long j, long j2) {
        zzpr zzprVar = this.zzb;
        if (zzprVar == null) {
            throw null;
        }
        zzprVar.zzg(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final int zzf(zzqj zzqjVar) throws IOException {
        zzps zzpsVar;
        zzpr zzprVar = this.zzb;
        if (zzprVar == null || (zzpsVar = this.zzc) == null) {
            throw null;
        }
        return zzprVar.zzf(zzpsVar, zzqjVar);
    }
}
