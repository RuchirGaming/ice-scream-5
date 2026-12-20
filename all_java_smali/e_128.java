package com.iab.omid.library.inmobi.b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.inmobi.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class e implements com.iab.omid.library.inmobi.a.c, b.a {
    private static e a;
    private float b = 0.0f;
    private final com.iab.omid.library.inmobi.a.e c;
    private final com.iab.omid.library.inmobi.a.b d;
    private com.iab.omid.library.inmobi.a.d e;
    private a f;

    public e(com.iab.omid.library.inmobi.a.e eVar, com.iab.omid.library.inmobi.a.b bVar) {
        this.c = eVar;
        this.d = bVar;
    }

    public static e a() {
        if (a == null) {
            a = new e(new com.iab.omid.library.inmobi.a.e(), new com.iab.omid.library.inmobi.a.b());
        }
        return a;
    }

    private a e() {
        if (this.f == null) {
            this.f = a.a();
        }
        return this.f;
    }

    @Override // com.iab.omid.library.inmobi.a.c
    public void a(float f) {
        this.b = f;
        Iterator<com.iab.omid.library.inmobi.adsession.a> it = e().c().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f);
        }
    }

    public void a(Context context) {
        this.e = this.c.a(new Handler(), context, this.d.a(), this);
    }

    @Override // com.iab.omid.library.inmobi.b.b.a
    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().a();
        } else {
            TreeWalker.getInstance().c();
        }
    }

    public void b() {
        b.a().a(this);
        b.a().b();
        if (b.a().d()) {
            TreeWalker.getInstance().a();
        }
        this.e.a();
    }

    public void c() {
        TreeWalker.getInstance().b();
        b.a().c();
        this.e.b();
    }

    public float d() {
        return this.b;
    }
}
