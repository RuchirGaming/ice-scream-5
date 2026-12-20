package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzdae extends zzfaw implements zzcwh, zzazi, zzajc, zzcyp, zzcwz, zzcye, com.google.android.gms.ads.internal.overlay.zzo, zzcwv {
    private final zzdac zza = new zzdac(this, null);

    @Nullable
    private zzefe zzb;

    @Nullable
    private zzefi zzc;

    @Nullable
    private zzeoq zzd;

    @Nullable
    private zzerw zze;

    private static <T> void zzq(T t, zzdad<T> zzdadVar) {
        if (t != null) {
            zzdadVar.zza(t);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final void onAdClicked() {
        zzq(this.zzb, zzczc.zza);
        zzq(this.zzc, zzczd.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcye
    public final void zzK() {
        zzq(this.zzd, zzczj.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final void zza(final String str, final String str2) {
        zzq(this.zzb, new zzdad(str, str2) { // from class: com.google.android.gms.internal.ads.zzcze
            private final String zza;
            private final String zzb;

            {
                this.zza = str;
                this.zzb = str2;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzefe) obj).zza(this.zza, this.zzb);
            }
        });
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbB() {
        zzq(this.zzd, zzczq.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbC() {
        zzq(this.zzd, zzczr.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbD(final int i) {
        zzq(this.zzd, new zzdad(i) { // from class: com.google.android.gms.internal.ads.zzczp
            private final int zza;

            {
                this.zza = i;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzeoq) obj).zzbD(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbT() {
        zzq(this.zzd, zzczs.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzby() {
        zzq(this.zzd, zzczo.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzbz() {
        zzq(this.zzb, zzczi.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zzc() {
        zzq(this.zzb, zzcyz.zza);
        zzq(this.zze, zzczk.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zzd() {
        zzq(this.zzb, zzczt.zza);
        zzq(this.zze, zzczu.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zze() {
        zzq(this.zzb, zzczv.zza);
        zzq(this.zze, zzczw.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zzf(final zzbxv zzbxvVar, final String str, final String str2) {
        zzq(this.zzb, new zzdad(zzbxvVar, str, str2) { // from class: com.google.android.gms.internal.ads.zzczz
            private final zzbxv zza;
            private final String zzb;
            private final String zzc;

            {
                this.zza = zzbxvVar;
                this.zzb = str;
                this.zzc = str2;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
            }
        });
        zzq(this.zze, new zzdad(zzbxvVar, str, str2) { // from class: com.google.android.gms.internal.ads.zzdaa
            private final zzbxv zza;
            private final String zzb;
            private final String zzc;

            {
                this.zza = zzbxvVar;
                this.zzb = str;
                this.zzc = str2;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzerw) obj).zzf(this.zza, this.zzb, this.zzc);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zzg() {
        zzq(this.zzb, zzczx.zza);
        zzq(this.zze, zzczy.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwh
    public final void zzh() {
        zzq(this.zzb, zzcza.zza);
        zzq(this.zze, zzczb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcwv
    public final void zzi(final zzazm zzazmVar) {
        zzq(this.zze, new zzdad(zzazmVar) { // from class: com.google.android.gms.internal.ads.zzczm
            private final zzazm zza;

            {
                this.zza = zzazmVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzerw) obj).zzi(this.zza);
            }
        });
        zzq(this.zzb, new zzdad(zzazmVar) { // from class: com.google.android.gms.internal.ads.zzczn
            private final zzazm zza;

            {
                this.zza = zzazmVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzefe) obj).zzi(this.zza);
            }
        });
    }

    public final zzdac zzj() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcyp
    public final void zzk(final zzazz zzazzVar) {
        zzq(this.zzb, new zzdad(zzazzVar) { // from class: com.google.android.gms.internal.ads.zzczf
            private final zzazz zza;

            {
                this.zza = zzazzVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzefe) obj).zzk(this.zza);
            }
        });
        zzq(this.zze, new zzdad(zzazzVar) { // from class: com.google.android.gms.internal.ads.zzczg
            private final zzazz zza;

            {
                this.zza = zzazzVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzerw) obj).zzk(this.zza);
            }
        });
        zzq(this.zzd, new zzdad(zzazzVar) { // from class: com.google.android.gms.internal.ads.zzczh
            private final zzazz zza;

            {
                this.zza = zzazzVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzeoq) obj).zzk(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfaw
    public final void zzl() {
        zzq(this.zze, zzczl.zza);
    }
}
