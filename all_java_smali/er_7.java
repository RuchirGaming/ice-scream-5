package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class er {
    private final Context a;
    private final et b;
    private final aiz c = new a(this);
    private final aiw d = aix.a();

    public er(Context context, hg hgVar, ev evVar) {
        this.a = context.getApplicationContext();
        this.b = new et(context, hgVar, evVar);
    }

    public final void a() {
        this.b.a(et.a.WEBVIEW);
    }

    public final void b() {
        this.b.b(et.a.WEBVIEW);
    }

    public final void c() {
        this.d.a(this.a, this.c);
        this.b.a(et.a.BROWSER);
    }

    final void d() {
        this.b.b(et.a.BROWSER);
        this.d.b(this.a, this.c);
    }

    public final void e() {
        this.d.a(this.a, this.c);
    }

    public final void f() {
        this.d.b(this.a, this.c);
    }

    public final void a(kc.a aVar) {
        this.b.a(aVar);
    }

    static class a implements aiz {
        private WeakReference<Activity> a;
        private final er b;

        a(er erVar) {
            this.b = erVar;
        }

        @Override // com.yandex.mobile.ads.impl.aiz
        public final void a(Activity activity) {
            WeakReference<Activity> weakReference = this.a;
            if (weakReference == null || !activity.equals(weakReference.get())) {
                return;
            }
            this.b.d();
        }

        @Override // com.yandex.mobile.ads.impl.aiz
        public final void b(Activity activity) {
            if (this.a == null) {
                this.a = new WeakReference<>(activity);
            }
        }
    }
}
