package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzfem {
    private final String zza;
    private final zzfel zzb;
    private zzfel zzc;

    /* synthetic */ zzfem(String str, zzfek zzfekVar) {
        zzfel zzfelVar = new zzfel(null);
        this.zzb = zzfelVar;
        this.zzc = zzfelVar;
        if (str == null) {
            throw null;
        }
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzfel zzfelVar = this.zzb.zzb;
        String str = "";
        while (zzfelVar != null) {
            Object obj = zzfelVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzfelVar = zzfelVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzfem zza(@NullableDecl Object obj) {
        zzfel zzfelVar = new zzfel(null);
        this.zzc.zzb = zzfelVar;
        this.zzc = zzfelVar;
        zzfelVar.zza = obj;
        return this;
    }
}
