package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzuq implements zzwe {
    private final List<zzjq> zza;

    public zzuq() {
        this(0);
    }

    private final zzvu zzb(zzwd zzwdVar) {
        return new zzvu(zzd(zzwdVar));
    }

    private final zzwi zzc(zzwd zzwdVar) {
        return new zzwi(zzd(zzwdVar));
    }

    private final List<zzjq> zzd(zzwd zzwdVar) {
        String str;
        int i;
        List<byte[]> listSingletonList;
        zzahd zzahdVar = new zzahd(zzwdVar.zzd);
        List<zzjq> arrayList = this.zza;
        while (zzahdVar.zzd() > 0) {
            int iZzn = zzahdVar.zzn();
            int iZzg = zzahdVar.zzg() + zzahdVar.zzn();
            if (iZzn == 134) {
                arrayList = new ArrayList<>();
                int iZzn2 = zzahdVar.zzn() & 31;
                for (int i2 = 0; i2 < iZzn2; i2++) {
                    String strZzE = zzahdVar.zzE(3, zzfeg.zzc);
                    int iZzn3 = zzahdVar.zzn();
                    int i3 = iZzn3 & 128;
                    if (i3 != 0) {
                        i = iZzn3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte bZzn = (byte) zzahdVar.zzn();
                    zzahdVar.zzk(1);
                    if (i3 != 0) {
                        int i4 = zzafu.zza;
                        listSingletonList = Collections.singletonList((bZzn & SignedBytes.MAX_POWER_OF_TWO) != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    zzjp zzjpVar = new zzjp();
                    zzjpVar.zzj(str);
                    zzjpVar.zzd(strZzE);
                    zzjpVar.zzB(i);
                    zzjpVar.zzl(listSingletonList);
                    arrayList.add(zzjpVar.zzD());
                }
            }
            zzahdVar.zzh(iZzg);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzwe
    public final zzwg zza(int i, zzwd zzwdVar) {
        if (i == 2) {
            return new zzvk(new zzuv(zzc(zzwdVar)));
        }
        if (i == 3 || i == 4) {
            return new zzvk(new zzvh(zzwdVar.zzb));
        }
        if (i == 21) {
            return new zzvk(new zzvf());
        }
        if (i == 27) {
            return new zzvk(new zzvc(zzb(zzwdVar), false, false));
        }
        if (i == 36) {
            return new zzvk(new zzve(zzb(zzwdVar)));
        }
        if (i == 89) {
            return new zzvk(new zzus(zzwdVar.zzc));
        }
        if (i != 129) {
            if (i == 138) {
                return new zzvk(new zzur(zzwdVar.zzb));
            }
            if (i == 172) {
                return new zzvk(new zzum(zzwdVar.zzb));
            }
            if (i == 257) {
                return new zzvt(new zzvj(MimeTypes.APPLICATION_AIT));
            }
            if (i == 134) {
                return new zzvt(new zzvj(MimeTypes.APPLICATION_SCTE35));
            }
            if (i != 135) {
                switch (i) {
                    case 15:
                        return new zzvk(new zzup(false, zzwdVar.zzb));
                    case 16:
                        return new zzvk(new zzuy(zzc(zzwdVar)));
                    case 17:
                        return new zzvk(new zzvg(zzwdVar.zzb));
                    default:
                        return null;
                }
            }
        }
        return new zzvk(new zzuj(zzwdVar.zzb));
    }

    public zzuq(int i) {
        this.zza = zzfgz.zzi();
    }
}
