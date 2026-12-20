package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfws;
import com.google.android.gms.internal.ads.zzfwt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzfws<MessageType extends zzfwt<MessageType, BuilderType>, BuilderType extends zzfws<MessageType, BuilderType>> implements zzfzt {
    @Override // 
    public abstract BuilderType zzab();

    protected abstract BuilderType zzac(MessageType messagetype);

    @Override // com.google.android.gms.internal.ads.zzfzt
    public final /* bridge */ /* synthetic */ zzfzt zzad(zzfzu zzfzuVar) {
        if (zzbe().getClass().isInstance(zzfzuVar)) {
            return zzac((zzfwt) zzfzuVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
