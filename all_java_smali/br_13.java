package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.os.ResultReceiver;
import com.yandex.mobile.ads.impl.akl;
import com.yandex.mobile.ads.impl.eq;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.hs;
import com.yandex.mobile.ads.impl.ht;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class br {
    private AdTapHandler a;

    public final eq a(Context context, hg hgVar, ResultReceiver resultReceiver) {
        if (this.a != null) {
            ht htVarA = hs.a().a(context);
            if (htVarA != null && htVarA.c()) {
                return new h(this.a);
            }
        }
        return new akl(context, hgVar, resultReceiver);
    }

    final void a(AdTapHandler adTapHandler) {
        this.a = adTapHandler;
    }
}
