package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zztx {
    private final zzty zza = new zzty();
    private final zzahd zzb = new zzahd(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int zzc = -1;
    private int zzd;
    private boolean zze;

    zztx() {
    }

    private final int zzf(int i) {
        int i2;
        int i3 = 0;
        this.zzd = 0;
        do {
            int i4 = this.zzd;
            int i5 = i + i4;
            zzty zztyVar = this.zza;
            if (i5 >= zztyVar.zzc) {
                break;
            }
            int[] iArr = zztyVar.zzf;
            this.zzd = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final void zza() {
        this.zza.zza();
        this.zzb.zza(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final zzty zzc() {
        return this.zza;
    }

    public final zzahd zzd() {
        return this.zzb;
    }

    public final void zze() {
        if (this.zzb.zzi().length == 65025) {
            return;
        }
        zzahd zzahdVar = this.zzb;
        zzahdVar.zzb(Arrays.copyOf(zzahdVar.zzi(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.zzb.zze())), this.zzb.zze());
    }

    public final boolean zzb(zzps zzpsVar) throws IOException {
        if (this.zze) {
            this.zze = false;
            this.zzb.zza(0);
        }
        while (true) {
            if (this.zze) {
                return true;
            }
            int i = this.zzc;
            if (i < 0) {
                if (!this.zza.zzb(zzpsVar, -1L) || !this.zza.zzc(zzpsVar, true)) {
                    return false;
                }
                zzty zztyVar = this.zza;
                int iZzf = zztyVar.zzd;
                if ((zztyVar.zza & 1) == 1 && this.zzb.zze() == 0) {
                    iZzf += zzf(0);
                    i = this.zzd;
                } else {
                    i = 0;
                }
                ((zzpo) zzpsVar).zze(iZzf, false);
                this.zzc = i;
            }
            int iZzf2 = zzf(i);
            int i2 = this.zzc + this.zzd;
            if (iZzf2 > 0) {
                zzahd zzahdVar = this.zzb;
                zzahdVar.zzc(zzahdVar.zze() + iZzf2);
                ((zzpo) zzpsVar).zzb(this.zzb.zzi(), this.zzb.zze(), iZzf2, false);
                zzahd zzahdVar2 = this.zzb;
                zzahdVar2.zzf(zzahdVar2.zze() + iZzf2);
                this.zze = this.zza.zzf[i2 + (-1)] != 255;
            }
            if (i2 == this.zza.zzc) {
                i2 = -1;
            }
            this.zzc = i2;
        }
    }
}
