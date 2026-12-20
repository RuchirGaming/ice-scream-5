package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.Window;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class j implements l {
    j() {
    }

    @Override // com.yandex.mobile.ads.impl.l
    public final k a(Context context, RelativeLayout relativeLayout, n nVar, Intent intent, Window window) {
        String stringExtra = intent.getStringExtra("extra_browser_url");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return new i(context, relativeLayout, nVar, window, stringExtra);
    }
}
