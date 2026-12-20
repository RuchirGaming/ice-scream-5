package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzjw {
    private String zza;
    private Uri zzb;
    private final List<Integer> zzd = Collections.emptyList();
    private final Map<String, String> zzc = Collections.emptyMap();
    private final List zze = Collections.emptyList();
    private final List zzf = Collections.emptyList();

    public final zzjw zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzjw zzb(Uri uri) {
        this.zzb = uri;
        return this;
    }

    public final zzkd zzc() {
        zzkc zzkcVar;
        Uri uri = this.zzb;
        if (uri != null) {
            zzkc zzkcVar2 = new zzkc(uri, null, null, null, this.zze, null, this.zzf, null, null);
            String string = this.zza;
            if (string == null) {
                string = uri.toString();
            }
            this.zza = string;
            zzkcVar = zzkcVar2;
        } else {
            zzkcVar = null;
        }
        String str = this.zza;
        if (str != null) {
            return new zzkd(str, new zzjy(0L, Long.MIN_VALUE, false, false, false, null), zzkcVar, new zzkb(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f), zzkg.zza, null);
        }
        throw null;
    }
}
