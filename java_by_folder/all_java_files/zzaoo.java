package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaoo {
    private final zzalu[] zza;
    private final zzalv zzb;
    private zzalu zzc;

    public zzaoo(zzalu[] zzaluVarArr, zzalv zzalvVar) {
        this.zza = zzaluVarArr;
        this.zzb = zzalvVar;
    }

    public final void zza() {
        if (this.zzc != null) {
            this.zzc = null;
        }
    }

    public final zzalu zzb(zzalt zzaltVar, Uri uri) throws InterruptedException, IOException {
        zzalu zzaluVar = this.zzc;
        if (zzaluVar != null) {
            return zzaluVar;
        }
        for (zzalu zzaluVar2 : this.zza) {
            try {
                if (zzaluVar2.zzf(zzaltVar)) {
                    this.zzc = zzaluVar2;
                    zzaltVar.zzg();
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th) {
                zzaltVar.zzg();
                throw th;
            }
            zzaltVar.zzg();
        }
        zzalu zzaluVar3 = this.zzc;
        if (zzaluVar3 != null) {
            zzaluVar3.zzd(this.zzb);
            return this.zzc;
        }
        String strZzn = zzarj.zzn(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzn).length() + 58);
        sb.append("None of the available extractors (");
        sb.append(strZzn);
        sb.append(") could read the stream.");
        throw new zzapm(sb.toString(), uri);
    }
}
