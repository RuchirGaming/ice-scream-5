package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aop {
    private final Executor a = Executors.newSingleThreadExecutor();

    public interface b {
        void a(Bitmap bitmap);
    }

    public final void a(Bitmap bitmap, b bVar) {
        this.a.execute(new a(bitmap, bVar));
    }

    private static final class a implements Runnable {
        private final Bitmap c;
        private final b d;
        private final aou b = new aou();
        private final Handler a = new Handler(Looper.getMainLooper());

        a(Bitmap bitmap, b bVar) {
            this.c = bitmap;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final Bitmap bitmapA = aou.a(this.c);
            this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.aop.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.d.a(bitmapA);
                }
            });
        }
    }
}
