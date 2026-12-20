package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class an {
    private static volatile an a;
    private static final Object b = new Object();

    public static an a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new an();
                }
            }
        }
        return a;
    }

    public final synchronized void a(Context context, arm armVar) {
        cd.a(context).a(armVar);
    }

    public final void a(Context context, final Object obj) {
        cd.a(context).a(new arn.a() { // from class: com.yandex.mobile.ads.impl.an.1
            @Override // com.yandex.mobile.ads.impl.arn.a
            public final boolean a(arm<?> armVar) {
                return obj.equals(armVar.e());
            }
        });
    }
}
