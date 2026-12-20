package com.yandex.mobile.ads.impl;

import android.view.TextureView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apl {
    private final arb a;
    private final arc b;

    public apl(arb arbVar, arc arcVar) {
        this.a = arbVar;
        this.b = arcVar;
    }

    public final void a(aqo aqoVar) {
        TextureView textureViewB = aqoVar.b();
        textureViewB.setAlpha(0.0f);
        textureViewB.animate().setDuration(500L).alpha(1.0f).withStartAction(new b(aqoVar, this.b)).withEndAction(new a(aqoVar, this.a)).start();
    }

    private static final class b implements Runnable {
        private final aqo a;
        private final arc b;

        b(aqo aqoVar, arc arcVar) {
            this.a = aqoVar;
            this.b = arcVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a().a().setVisibility(8);
            this.a.b().setVisibility(0);
        }
    }

    private static final class a implements Runnable {
        private final aqo a;
        private final arb b;

        a(aqo aqoVar, arb arbVar) {
            this.a = aqoVar;
            this.b = arbVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.a(this.a.c().a());
        }
    }
}
