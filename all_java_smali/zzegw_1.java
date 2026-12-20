package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.tapjoy.TapjoyConstants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzegw implements zzeld<zzegx> {
    private final zzflb zza;
    private final zzdnl zzb;
    private final zzdro zzc;
    private final zzegy zzd;

    public zzegw(zzflb zzflbVar, zzdnl zzdnlVar, zzdro zzdroVar, zzegy zzegyVar) {
        this.zza = zzflbVar;
        this.zzb = zzdnlVar;
        this.zzc = zzdroVar;
        this.zzd = zzegyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzegx> zza() {
        if (zzffa.zzc((String) zzbba.zzc().zzb(zzbfq.zzaW)) || this.zzd.zzb() || !this.zzc.zze()) {
            return zzfks.zza(new zzegx(new Bundle(), null));
        }
        this.zzd.zza(true);
        return this.zza.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzegv
            private final zzegw zza;

            {
                this.zza = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzb();
            }
        });
    }

    final /* synthetic */ zzegx zzb() throws Exception {
        List<String> listAsList = Arrays.asList(((String) zzbba.zzc().zzb(zzbfq.zzaW)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : listAsList) {
            try {
                zzeub zzeubVarZzb = this.zzb.zzb(str, new JSONObject());
                zzeubVarZzb.zzn();
                Bundle bundle2 = new Bundle();
                try {
                    zzbty zzbtyVarZzA = zzeubVarZzb.zzA();
                    if (zzbtyVarZzA != null) {
                        bundle2.putString("sdk_version", zzbtyVarZzA.toString());
                    }
                } catch (zzetp unused) {
                }
                try {
                    zzbty zzbtyVarZzz = zzeubVarZzb.zzz();
                    if (zzbtyVarZzz != null) {
                        bundle2.putString(TapjoyConstants.TJC_ADAPTER_VERSION, zzbtyVarZzz.toString());
                    }
                } catch (zzetp unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (zzetp unused3) {
            }
        }
        return new zzegx(bundle, null);
    }
}
