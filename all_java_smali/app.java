package com.yandex.mobile.ads.impl;

import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class app implements awc {
    private final aim a;
    private final apn b = new apn();

    public app(aim aimVar) {
        this.a = aimVar;
    }

    @Override // com.yandex.mobile.ads.impl.awc
    public final void a(long j, long j2) {
        aqo aqoVarA = this.a.a();
        if (aqoVarA != null) {
            long j3 = (j - j2) / 1000;
            aqoVarA.c().a().b().setText(String.format(Locale.US, "%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60)));
        }
    }
}
