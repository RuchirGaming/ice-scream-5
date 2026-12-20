package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Kh {
    private final c a;

    static class a implements c {
        private final Fh a;

        public a(Context context) {
            this.a = new Fh(context);
        }

        @Override // com.yandex.metrica.impl.ob.Kh.c
        public Gh a() {
            return this.a;
        }
    }

    static class b implements c {
        private final Jh a;

        public b(Context context) {
            this.a = new Jh(context);
        }

        @Override // com.yandex.metrica.impl.ob.Kh.c
        public Gh a() {
            return this.a;
        }
    }

    interface c {
        Gh a();
    }

    public Kh(Context context) {
        this(Build.VERSION.SDK_INT >= 26 ? new a(context) : new b(context));
    }

    public Gh a() {
        return this.a.a();
    }

    Kh(c cVar) {
        this.a = cVar;
    }
}
