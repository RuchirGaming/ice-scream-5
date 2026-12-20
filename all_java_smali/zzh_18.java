package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzh extends Handler {
    public zzh() {
    }

    public zzh(Looper looper) {
        super(looper);
    }

    public zzh(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }
}
