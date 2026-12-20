package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqf {
    public static void a(aqo aqoVar, aqv aqvVar, Bitmap bitmap) {
        aqvVar.setAlpha(0.0f);
        aqvVar.animate().alpha(1.0f).setDuration(700L).withStartAction(new b(aqvVar, bitmap)).withEndAction(new a(aqoVar, aqvVar)).start();
    }

    private static class b implements Runnable {
        private final aqv a;
        private final Bitmap b;

        b(aqv aqvVar, Bitmap bitmap) {
            this.a = aqvVar;
            this.b = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setBackground(new BitmapDrawable(this.a.getResources(), this.b));
            this.a.setVisibility(0);
        }
    }

    private static class a implements Runnable {
        private final aqo a;
        private final aqv b;

        a(aqo aqoVar, aqv aqvVar) {
            this.a = aqoVar;
            this.b = aqvVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b().setVisibility(4);
            this.b.a().setVisibility(0);
        }
    }
}
