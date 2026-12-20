package com.yandex.metrica.impl.ob;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Nh {
    private final Gy a;

    public static class a implements Runnable {
        private final Yh a;
        private final Bundle b;
        private final Vh c;

        public a(Yh yh, Bundle bundle) {
            this(yh, bundle, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.a(this.b, this.c);
            } catch (Throwable unused) {
                Vh vh = this.c;
                if (vh != null) {
                    vh.a();
                }
            }
        }

        public a(Yh yh, Bundle bundle, Vh vh) {
            this.a = yh;
            this.b = bundle;
            this.c = vh;
        }
    }

    public Nh() {
        this(Ba.g().p().a());
    }

    public void a(Yh yh, Bundle bundle) {
        this.a.execute(new a(yh, bundle));
    }

    Nh(Gy gy) {
        this.a = gy;
    }

    public void a(Yh yh, Bundle bundle, Vh vh) {
        this.a.execute(new a(yh, bundle, vh));
    }

    public Gy a() {
        return this.a;
    }
}
