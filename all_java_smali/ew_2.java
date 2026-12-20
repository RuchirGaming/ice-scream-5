package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ew implements ey {
    private final Context a;
    private final an b = an.a();

    public ew(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.ey
    public final void a(String str) {
        this.b.a(this.a, (arm) new cg(str, new a(str)));
    }

    private static class a implements asp.a<arl> {
        private final String a;

        @Override // com.yandex.mobile.ads.impl.aro.b
        public final /* synthetic */ void a(Object obj) {
            Integer.valueOf(((arl) obj).a);
        }

        a(String str) {
            this.a = str;
        }

        @Override // com.yandex.mobile.ads.impl.aro.a
        public final void a(arz arzVar) {
            arzVar.toString();
        }
    }
}
