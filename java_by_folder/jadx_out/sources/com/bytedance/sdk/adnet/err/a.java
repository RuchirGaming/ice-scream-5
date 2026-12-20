package com.bytedance.sdk.adnet.err;

import android.content.Intent;
import com.bytedance.sdk.adnet.core.i;

/* JADX INFO: compiled from: AuthFailureError.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a extends VAdError {
    private Intent b;

    public a(i iVar) {
        super(iVar);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.b != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}
