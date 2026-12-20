package com.google.android.gms.internal.ads;

import kotlin.text.Typography;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum zzfby implements zzfyo {
    BLOCKED_REASON_UNKNOWN(1),
    BLOCKED_REASON_BACKGROUND(2);

    private static final zzfyp<zzfby> zzc = new zzfyp<zzfby>() { // from class: com.google.android.gms.internal.ads.zzfbw
    };
    private final int zzd;

    zzfby(int i) {
        this.zzd = i;
    }

    public static zzfby zzb(int i) {
        if (i == 1) {
            return BLOCKED_REASON_UNKNOWN;
        }
        if (i != 2) {
            return null;
        }
        return BLOCKED_REASON_BACKGROUND;
    }

    public static zzfyq zzc() {
        return zzfbx.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
    }

    public final int zza() {
        return this.zzd;
    }
}
