package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeko implements zzeld<zzekp> {
    private final zzcaw zza;
    private final zzflb zzb;
    private final Context zzc;

    public zzeko(zzcaw zzcawVar, zzflb zzflbVar, Context context) {
        this.zza = zzcawVar;
        this.zzb = zzflbVar;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzekp> zza() {
        return this.zzb.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzekn
            private final zzeko zza;

            {
                this.zza = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzb();
            }
        });
    }

    final /* synthetic */ zzekp zzb() throws Exception {
        Long l;
        if (!this.zza.zzb(this.zzc)) {
            return new zzekp(null, null, null, null, null);
        }
        String strZzj = this.zza.zzj(this.zzc);
        String str = strZzj == null ? "" : strZzj;
        String strZzk = this.zza.zzk(this.zzc);
        String str2 = strZzk == null ? "" : strZzk;
        String strZzl = this.zza.zzl(this.zzc);
        String str3 = strZzl == null ? "" : strZzl;
        String strZzm = this.zza.zzm(this.zzc);
        String str4 = strZzm == null ? "" : strZzm;
        if ("TIME_OUT".equals(str2)) {
            l = (Long) zzbba.zzc().zzb(zzbfq.zzaa);
        } else {
            l = null;
        }
        return new zzekp(str, str2, str3, str4, l);
    }
}
