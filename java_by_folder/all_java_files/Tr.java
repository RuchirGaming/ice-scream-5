package com.yandex.metrica.impl.ob;

import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Tr implements InstallReferrerStateListener {
    final /* synthetic */ Zr a;
    final /* synthetic */ Ur b;

    Tr(Ur ur, Zr zr) {
        this.b = ur;
        this.a = zr;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i) {
        if (i == 0) {
            try {
                ReferrerDetails installReferrer = this.b.a.getInstallReferrer();
                this.a.a(new Xr(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds()));
            } catch (Throwable th) {
                this.a.a(th);
            }
        } else {
            this.a.a(new IllegalStateException("Referrer check failed with error " + i));
        }
        try {
            this.b.a.endConnection();
        } catch (Throwable unused) {
        }
    }
}
