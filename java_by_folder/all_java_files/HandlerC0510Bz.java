package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"HandlerLeak"})
public class HandlerC0510Bz extends Handler {
    public final /* synthetic */ WV A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bz != com.facebook.ads.internal.exoplayer2.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    public HandlerC0510Bz(WV wv, Looper looper) {
        super(looper);
        this.A00 = wv;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bz != com.facebook.ads.internal.exoplayer2.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.facebook.ads.internal.exoplayer2.drm.DefaultDrmSession<T> */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            byte[] bArr = (byte[]) message.obj;
            for (WW ww : this.A00.A09) {
                if (ww.A0N(bArr)) {
                    ww.A0J(message.what);
                    return;
                }
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
