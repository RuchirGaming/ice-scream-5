package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ans {
    private final dc a;
    private final com.yandex.mobile.ads.nativeads.j b;
    private final anr c;
    private final aof d;

    public ans(Context context, dc dcVar, com.yandex.mobile.ads.nativeads.am amVar) {
        this.a = dcVar;
        this.b = amVar.f();
        this.c = new anr(context);
        this.d = new aof(context);
    }

    public final void a(Context context, all allVar) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(allVar.d()));
        if (this.d.a(intent)) {
            Parcelable parcelableA = this.b.a(this.c.a(allVar.b()));
            if (parcelableA != null) {
                this.a.a(kc.b.SHORTCUT);
                String strC = allVar.c();
                Intent intent2 = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                intent2.putExtra("android.intent.extra.shortcut.NAME", strC);
                intent2.putExtra("android.intent.extra.shortcut.ICON", parcelableA);
                intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                intent2.putExtra("duplicate", false);
                try {
                    context.sendBroadcast(intent2);
                } catch (Exception unused) {
                }
            }
        }
    }
}
