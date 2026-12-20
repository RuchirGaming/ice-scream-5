package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.MobileAds;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ec implements eb<ht> {
    private final Context a;
    private final cq<ht> e = new cs();
    private final ea b = new ea();
    private final ed c = new ed();
    private final ef d = new ef();

    public ec(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.eb
    public final boolean a() {
        ht htVarA = hs.a().a(this.a);
        if (htVarA != null) {
            if (!(System.currentTimeMillis() >= htVarA.b()) && !(!MobileAds.getLibraryVersion().equals(htVarA.m()))) {
                if (!(hs.a().e() != htVarA.e())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.eb
    public final /* synthetic */ ht a(arl arlVar) {
        return this.e.b(arlVar);
    }
}
