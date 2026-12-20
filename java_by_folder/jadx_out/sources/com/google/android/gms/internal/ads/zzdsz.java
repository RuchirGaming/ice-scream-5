package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdsz implements zzgdq<zzfla<String>> {
    private final zzgeb<zzexl> zza;
    private final zzgeb<Context> zzb;

    public zzdsz(zzgeb<zzexl> zzgebVar, zzgeb<Context> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzexl zzexlVarZzb = this.zza.zzb();
        final CookieManager cookieManagerZzk = com.google.android.gms.ads.internal.zzs.zze().zzk(this.zzb.zzb());
        return zzeww.zzb(new Callable(cookieManagerZzk) { // from class: com.google.android.gms.internal.ads.zzdsv
            private final CookieManager zza;

            {
                this.zza = cookieManagerZzk;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                CookieManager cookieManager = this.zza;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) zzbba.zzc().zzb(zzbfq.zzaz));
            }
        }, zzexf.WEBVIEW_COOKIE, zzexlVarZzb).zzh(1L, TimeUnit.SECONDS).zzf(Exception.class, zzdsw.zza).zzi();
    }
}
