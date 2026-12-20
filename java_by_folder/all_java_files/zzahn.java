package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzahn implements zzage {
    private Message zza;
    private zzaho zzb;

    private zzahn() {
    }

    /* synthetic */ zzahn(zzahm zzahmVar) {
    }

    private final void zzd() {
        this.zza = null;
        this.zzb = null;
        zzaho.zzk(this);
    }

    @Override // com.google.android.gms.internal.ads.zzage
    public final void zza() {
        Message message = this.zza;
        if (message == null) {
            throw null;
        }
        message.sendToTarget();
        zzd();
    }

    public final zzahn zzb(Message message, zzaho zzahoVar) {
        this.zza = message;
        this.zzb = zzahoVar;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        if (message == null) {
            throw null;
        }
        boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        zzd();
        return zSendMessageAtFrontOfQueue;
    }
}
