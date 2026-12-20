package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdvw implements zzdap, zzazi, zzcwz, zzcwl {
    private final Context zza;
    private final zzetx zzb;
    private final zzete zzc;
    private final zzess zzd;
    private final zzdxo zze;
    private Boolean zzf;
    private final boolean zzg = ((Boolean) zzbba.zzc().zzb(zzbfq.zzeT)).booleanValue();
    private final zzexv zzh;
    private final String zzi;

    public zzdvw(Context context, zzetx zzetxVar, zzete zzeteVar, zzess zzessVar, zzdxo zzdxoVar, zzexv zzexvVar, String str) {
        this.zza = context;
        this.zzb = zzetxVar;
        this.zzc = zzeteVar;
        this.zzd = zzessVar;
        this.zze = zzdxoVar;
        this.zzh = zzexvVar;
        this.zzi = str;
    }

    private final boolean zze() {
        if (this.zzf == null) {
            synchronized (this) {
                if (this.zzf == null) {
                    String str = (String) zzbba.zzc().zzb(zzbfq.zzaY);
                    com.google.android.gms.ads.internal.zzs.zzc();
                    String strZzv = com.google.android.gms.ads.internal.util.zzr.zzv(this.zza);
                    boolean zMatches = false;
                    if (str != null && strZzv != null) {
                        try {
                            zMatches = Pattern.matches(str, strZzv);
                        } catch (RuntimeException e) {
                            com.google.android.gms.ads.internal.zzs.zzg().zzg(e, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.zzf = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.zzf.booleanValue();
    }

    private final zzexu zzf(String str) {
        zzexu zzexuVarZza = zzexu.zza(str);
        zzexuVarZza.zzg(this.zzc, null);
        zzexuVarZza.zzi(this.zzd);
        zzexuVarZza.zzc("request_id", this.zzi);
        if (!this.zzd.zzs.isEmpty()) {
            zzexuVarZza.zzc("ancn", this.zzd.zzs.get(0));
        }
        if (this.zzd.zzad) {
            com.google.android.gms.ads.internal.zzs.zzc();
            zzexuVarZza.zzc("device_connectivity", true != com.google.android.gms.ads.internal.util.zzr.zzI(this.zza) ? "offline" : CustomTabsCallback.ONLINE_EXTRAS_KEY);
            zzexuVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()));
            zzexuVarZza.zzc("offline_ad", "1");
        }
        return zzexuVarZza;
    }

    private final void zzg(zzexu zzexuVar) {
        if (!this.zzd.zzad) {
            this.zzh.zza(zzexuVar);
            return;
        }
        this.zze.zze(new zzdxq(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis(), this.zzc.zzb.zzb.zzb, this.zzh.zzb(zzexuVar), 2));
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final void onAdClicked() {
        if (this.zzd.zzad) {
            zzg(zzf(TJAdUnitConstants.String.CLICK));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zza(zzazm zzazmVar) {
        zzazm zzazmVar2;
        if (this.zzg) {
            int i = zzazmVar.zza;
            String str = zzazmVar.zzb;
            if (zzazmVar.zzc.equals(MobileAds.ERROR_DOMAIN) && (zzazmVar2 = zzazmVar.zzd) != null && !zzazmVar2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zzazm zzazmVar3 = zzazmVar.zzd;
                i = zzazmVar3.zza;
                str = zzazmVar3.zzb;
            }
            String strZza = this.zzb.zza(str);
            zzexu zzexuVarZzf = zzf("ifts");
            zzexuVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "adapter");
            if (i >= 0) {
                zzexuVarZzf.zzc("arec", String.valueOf(i));
            }
            if (strZza != null) {
                zzexuVarZzf.zzc("areec", strZza);
            }
            this.zzh.zza(zzexuVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdap
    public final void zzb() {
        if (zze()) {
            this.zzh.zza(zzf("adapter_impression"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzbz() {
        if (zze() || this.zzd.zzad) {
            zzg(zzf("impression"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzc(zzdey zzdeyVar) {
        if (this.zzg) {
            zzexu zzexuVarZzf = zzf("ifts");
            zzexuVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "exception");
            if (!TextUtils.isEmpty(zzdeyVar.getMessage())) {
                zzexuVarZzf.zzc(NotificationCompat.CATEGORY_MESSAGE, zzdeyVar.getMessage());
            }
            this.zzh.zza(zzexuVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzd() {
        if (this.zzg) {
            zzexv zzexvVar = this.zzh;
            zzexu zzexuVarZzf = zzf("ifts");
            zzexuVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "blocked");
            zzexvVar.zza(zzexuVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdap
    public final void zzk() {
        if (zze()) {
            this.zzh.zza(zzf("adapter_shown"));
        }
    }
}
