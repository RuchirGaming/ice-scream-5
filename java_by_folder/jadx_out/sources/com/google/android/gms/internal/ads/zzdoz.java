package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdoz implements zzdap, zzazi, zzcwz, zzcwl {
    private final Context zza;
    private final zzetx zzb;
    private final zzdpn zzc;
    private final zzete zzd;
    private final zzess zze;
    private final zzdxo zzf;
    private Boolean zzg;
    private final boolean zzh = ((Boolean) zzbba.zzc().zzb(zzbfq.zzeT)).booleanValue();

    public zzdoz(Context context, zzetx zzetxVar, zzdpn zzdpnVar, zzete zzeteVar, zzess zzessVar, zzdxo zzdxoVar) {
        this.zza = context;
        this.zzb = zzetxVar;
        this.zzc = zzdpnVar;
        this.zzd = zzeteVar;
        this.zze = zzessVar;
        this.zzf = zzdxoVar;
    }

    private final boolean zze() {
        if (this.zzg == null) {
            synchronized (this) {
                if (this.zzg == null) {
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
                    this.zzg = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.zzg.booleanValue();
    }

    private final zzdpm zzf(String str) {
        zzdpm zzdpmVarZza = this.zzc.zza();
        zzdpmVarZza.zza(this.zzd.zzb.zzb);
        zzdpmVarZza.zzb(this.zze);
        zzdpmVarZza.zzc(Constants.ParametersKeys.ACTION, str);
        if (!this.zze.zzs.isEmpty()) {
            zzdpmVarZza.zzc("ancn", this.zze.zzs.get(0));
        }
        if (this.zze.zzad) {
            com.google.android.gms.ads.internal.zzs.zzc();
            zzdpmVarZza.zzc("device_connectivity", true != com.google.android.gms.ads.internal.util.zzr.zzI(this.zza) ? "offline" : CustomTabsCallback.ONLINE_EXTRAS_KEY);
            zzdpmVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()));
            zzdpmVarZza.zzc("offline_ad", "1");
        }
        return zzdpmVarZza;
    }

    private final void zzg(zzdpm zzdpmVar) {
        if (!this.zze.zzad) {
            zzdpmVar.zzd();
            return;
        }
        this.zzf.zze(new zzdxq(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis(), this.zzd.zzb.zzb.zzb, zzdpmVar.zze(), 2));
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final void onAdClicked() {
        if (this.zze.zzad) {
            zzg(zzf(TJAdUnitConstants.String.CLICK));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zza(zzazm zzazmVar) {
        zzazm zzazmVar2;
        if (this.zzh) {
            zzdpm zzdpmVarZzf = zzf("ifts");
            zzdpmVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "adapter");
            int i = zzazmVar.zza;
            String str = zzazmVar.zzb;
            if (zzazmVar.zzc.equals(MobileAds.ERROR_DOMAIN) && (zzazmVar2 = zzazmVar.zzd) != null && !zzazmVar2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zzazm zzazmVar3 = zzazmVar.zzd;
                i = zzazmVar3.zza;
                str = zzazmVar3.zzb;
            }
            if (i >= 0) {
                zzdpmVarZzf.zzc("arec", String.valueOf(i));
            }
            String strZza = this.zzb.zza(str);
            if (strZza != null) {
                zzdpmVarZzf.zzc("areec", strZza);
            }
            zzdpmVarZzf.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdap
    public final void zzb() {
        if (zze()) {
            zzf("adapter_impression").zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzbz() {
        if (zze() || this.zze.zzad) {
            zzg(zzf("impression"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzc(zzdey zzdeyVar) {
        if (this.zzh) {
            zzdpm zzdpmVarZzf = zzf("ifts");
            zzdpmVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "exception");
            if (!TextUtils.isEmpty(zzdeyVar.getMessage())) {
                zzdpmVarZzf.zzc(NotificationCompat.CATEGORY_MESSAGE, zzdeyVar.getMessage());
            }
            zzdpmVarZzf.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzd() {
        if (this.zzh) {
            zzdpm zzdpmVarZzf = zzf("ifts");
            zzdpmVarZzf.zzc(IronSourceConstants.EVENTS_ERROR_REASON, "blocked");
            zzdpmVarZzf.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdap
    public final void zzk() {
        if (zze()) {
            zzf("adapter_shown").zzd();
        }
    }
}
