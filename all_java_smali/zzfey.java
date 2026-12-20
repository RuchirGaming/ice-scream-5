package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfey {
    private final zzfef zza;
    private final zzfev zzb;

    private zzfey(zzfev zzfevVar, byte[] bArr) {
        zzfee zzfeeVar = zzfee.zza;
        this.zzb = zzfevVar;
        this.zza = zzfeeVar;
    }

    public static zzfey zza(zzfef zzfefVar) {
        return new zzfey(new zzfev(zzfefVar), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Iterator<String> zzf(CharSequence charSequence) {
        return new zzfeu(this.zzb, this, charSequence);
    }

    public final List<String> zzc(CharSequence charSequence) {
        Iterator<String> itZzf = zzf(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZzf.hasNext()) {
            arrayList.add(itZzf.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Iterable<String> zzb(CharSequence charSequence) {
        if (charSequence != null) {
            return new zzfew(this, charSequence);
        }
        throw null;
    }
}
