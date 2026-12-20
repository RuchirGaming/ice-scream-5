package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgz extends zzhg {
    public zzgz(zzfy zzfyVar, String str, String str2, zzcn zzcnVar, int i, int i2) {
        super(zzfyVar, "TY1qARfzSNIbOKTsxZ2/qLqxXbprFPLtmSjGSoaLL0AXrx2GQJJzrWpvMiB9EXW+", "u/4CWKH1BBOS+RLAQ+X4TaSgp+NDB66fPGwtynaeTFs=", zzcnVar, i, 51);
    }

    @Override // com.google.android.gms.internal.ads.zzhg
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zze) {
            zzft zzftVar = new zzft((String) this.zzf.invoke(null, new Object[0]));
            this.zze.zzH(zzftVar.zza.longValue());
            this.zze.zzI(zzftVar.zzb.longValue());
        }
    }
}
