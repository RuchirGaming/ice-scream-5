package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqh {
    private final zzahd zza = new zzahd(10);

    public final zzxu zza(zzps zzpsVar, zzys zzysVar) throws Throwable {
        zzxu zzxuVarZza = null;
        int i = 0;
        while (true) {
            try {
                ((zzpo) zzpsVar).zzh(this.zza.zzi(), 0, 10, false);
                this.zza.zzh(0);
                if (this.zza.zzr() != 4801587) {
                    break;
                }
                this.zza.zzk(3);
                int iZzA = this.zza.zzA();
                int i2 = iZzA + 10;
                if (zzxuVarZza == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.zza.zzi(), 0, bArr, 0, 10);
                    ((zzpo) zzpsVar).zzh(bArr, 10, iZzA, false);
                    zzxuVarZza = zzyu.zza(bArr, i2, zzysVar, new zzxv());
                } else {
                    ((zzpo) zzpsVar).zzj(iZzA, false);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        zzpsVar.zzl();
        ((zzpo) zzpsVar).zzj(i, false);
        return zzxuVarZza;
    }
}
