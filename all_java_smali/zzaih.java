package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaih implements Handler.Callback, zzwv {
    final /* synthetic */ zzaii zza;
    private final Handler zzb;

    public zzaih(zzaii zzaiiVar, zzxr zzxrVar, byte[] bArr) {
        this.zza = zzaiiVar;
        Handler handlerZzh = zzaht.zzh(this);
        this.zzb = handlerZzh;
        zzxrVar.zzn(this, handlerZzh);
    }

    private final void zzb(long j) {
        zzaii zzaiiVar = this.zza;
        if (this != zzaiiVar.zzb) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            zzaiiVar.zzav();
            return;
        }
        try {
            zzaiiVar.zzY(j);
        } catch (zzid e) {
            this.zza.zzaj(e);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        zzb(zzaht.zzK(message.arg1, message.arg2));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwv
    public final void zza(zzxr zzxrVar, long j, long j2) {
        if (zzaht.zza >= 30) {
            zzb(j);
        } else {
            this.zzb.sendMessageAtFrontOfQueue(Message.obtain(this.zzb, 0, (int) (j >> 32), (int) j));
        }
    }
}
