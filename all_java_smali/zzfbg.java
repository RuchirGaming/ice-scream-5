package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfbg extends zzfbc {
    private String zza;
    private Boolean zzb;
    private Boolean zzc;

    zzfbg() {
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final zzfbc zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null clientVersion");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final zzfbc zzb(boolean z) {
        this.zzb = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final zzfbc zzc(boolean z) {
        this.zzc = true;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfbc
    public final zzfbd zzd() {
        String strConcat = this.zza == null ? " clientVersion" : "";
        if (this.zzb == null) {
            strConcat = strConcat.concat(" shouldGetAdvertisingId");
        }
        if (this.zzc == null) {
            strConcat = String.valueOf(strConcat).concat(" isGooglePlayServicesAvailable");
        }
        if (strConcat.isEmpty()) {
            return new zzfbh(this.zza, this.zzb.booleanValue(), this.zzc.booleanValue(), null);
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }
}
