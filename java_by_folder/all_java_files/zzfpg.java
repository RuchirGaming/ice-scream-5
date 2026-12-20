package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpg extends zzfmf<zzfsr> {
    public zzfpg() {
        super(zzfsr.class, new zzfpe(zzfmj.class));
    }

    public static final void zzk(zzfsr zzfsrVar) throws GeneralSecurityException {
        zzfwh.zzb(zzfsrVar.zza(), 0);
        if (zzfsrVar.zzd().zzc() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        zzl(zzfsrVar.zzc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzl(zzfsx zzfsxVar) throws GeneralSecurityException {
        if (zzfsxVar.zzc() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        zzfso zzfsoVar = zzfso.UNKNOWN_HASH;
        int iOrdinal = zzfsxVar.zza().ordinal();
        if (iOrdinal == 1) {
            if (zzfsxVar.zzc() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 2) {
            if (zzfsxVar.zzc() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 3) {
            if (zzfsxVar.zzc() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iOrdinal == 4) {
            if (zzfsxVar.zzc() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iOrdinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (zzfsxVar.zzc() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfsr.zze(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzk((zzfsr) zzfzuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfsu, zzfsr> zzi() {
        return new zzfpf(this, zzfsu.class);
    }
}
