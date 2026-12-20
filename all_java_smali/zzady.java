package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzady implements zzaef {
    private final boolean zza;
    private final ArrayList<zzafp> zzb = new ArrayList<>(1);
    private int zzc;
    private zzaej zzd;

    protected zzady(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final void zzb(zzafp zzafpVar) {
        if (zzafpVar == null) {
            throw null;
        }
        if (this.zzb.contains(zzafpVar)) {
            return;
        }
        this.zzb.add(zzafpVar);
        this.zzc++;
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public Map zze() {
        return Collections.emptyMap();
    }

    protected final void zzg(zzaej zzaejVar) {
        for (int i = 0; i < this.zzc; i++) {
            this.zzb.get(i).zzb(this, zzaejVar, this.zza);
        }
    }

    protected final void zzh(zzaej zzaejVar) {
        this.zzd = zzaejVar;
        for (int i = 0; i < this.zzc; i++) {
            this.zzb.get(i).zzc(this, zzaejVar, this.zza);
        }
    }

    protected final void zzi(int i) {
        zzaej zzaejVar = this.zzd;
        int i2 = zzaht.zza;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            this.zzb.get(i3).zzd(this, zzaejVar, this.zza, i);
        }
    }

    protected final void zzj() {
        zzaej zzaejVar = this.zzd;
        int i = zzaht.zza;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            this.zzb.get(i2).zze(this, zzaejVar, this.zza);
        }
        this.zzd = null;
    }
}
