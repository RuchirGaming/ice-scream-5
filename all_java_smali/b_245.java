package com.iab.omid.library.ironsrc.b;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b {
    private static b a = new b();
    private Context b;
    private boolean c;
    private boolean d;
    private a e;

    public interface a {
    }

    private b() {
    }

    public static b a() {
        return a;
    }

    private void e() {
        boolean z = !this.d;
        Iterator<com.iab.omid.library.ironsrc.adsession.a> it = com.iab.omid.library.ironsrc.b.a.a().b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(z);
        }
    }

    public void a(Context context) {
        this.b = context.getApplicationContext();
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public void b() {
        this.c = true;
        e();
    }

    public void c() {
        this.c = false;
        this.d = false;
        this.e = null;
    }

    public boolean d() {
        return !this.d;
    }
}
