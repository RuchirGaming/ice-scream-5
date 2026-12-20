package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class zz implements zw {
    private final View a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final aaa c;
    private boolean d;

    zz(View view, aaa aaaVar) {
        this.a = view;
        view.setVisibility(8);
        this.c = aaaVar;
    }

    @Override // com.yandex.mobile.ads.impl.zw
    public final View a() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.zw
    public final void b() {
        if (this.d) {
            return;
        }
        this.b.postDelayed(new a(this.a), 200L);
    }

    @Override // com.yandex.mobile.ads.impl.zw
    public final void a(boolean z) {
        this.d = true;
        this.b.removeCallbacksAndMessages(null);
        this.a.setVisibility(z ? 8 : 0);
    }

    private static class a implements Runnable {
        private final WeakReference<View> a;

        a(View view) {
            this.a = new WeakReference<>(view);
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a.get();
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }
}
