package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbhn {
    public static final zzbgs<Long> zza = zzbgs.zzb("gads:ad_loader:timeout_ms", DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
    public static final zzbgs<Long> zzb = zzbgs.zzb("gads:rendering:timeout_ms", DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
    public static final zzbgs<Long> zzc = zzbgs.zzb("gads:resolve_future:default_timeout_ms", 30000);
}
