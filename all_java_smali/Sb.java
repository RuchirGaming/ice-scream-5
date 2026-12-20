package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sb {
    private final Context a;
    private final String b;
    private final Tb c;
    private final Jj d;
    private final C1841ta e;
    private final C1901vi f;

    public Sb(Context context, Tb tb, Jj jj) {
        this(context, new C1841ta(), tb, jj);
    }

    Sb(Context context, C1841ta c1841ta, Tb tb, Jj jj) {
        this.f = new C1901vi();
        this.a = context;
        this.e = c1841ta;
        this.b = c1841ta.b(context).getAbsolutePath();
        this.c = tb;
        this.d = jj;
    }

    public synchronized void a() {
        if (Ia.a() && !this.d.p()) {
            a(this.a.getFilesDir().getAbsolutePath() + "/YandexMetricaNativeCrashes", new Pb(this));
        }
        a(this.b, new Qb(this));
    }

    private void a(String str, InterfaceC1602jy<Boolean> interfaceC1602jy) {
        for (String str2 : a(str)) {
            a(str + "/" + str2, interfaceC1602jy, false);
        }
    }

    private String[] a(String str) {
        File fileA = this.e.a(str);
        if (!fileA.mkdir() && !fileA.exists()) {
            return new String[0];
        }
        String[] list = fileA.list(new Rb(this));
        return list != null ? list : new String[0];
    }

    public void a(String str, InterfaceC1602jy<Boolean> interfaceC1602jy, boolean z) {
        try {
            byte[] bArrD = Ia.d(str);
            if (!C1818sd.a(bArrD)) {
                String strA = Ia.a(AbstractC1443e.a(this.f.a(bArrD)));
                if (z) {
                    this.c.a(strA);
                } else {
                    this.c.b(strA);
                }
            }
            interfaceC1602jy.a(true);
        } catch (Throwable unused) {
            try {
                interfaceC1602jy.a(false);
            } finally {
                this.e.a(str).delete();
            }
        }
    }
}
