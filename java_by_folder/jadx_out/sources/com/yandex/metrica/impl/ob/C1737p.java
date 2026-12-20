package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.google.android.exoplayer2.offline.DownloadService;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1737p implements Aa.a {
    private final Set<Integer> a;
    private final Set<Integer> b;
    private volatile a c;
    private boolean d;
    private final Aa e;
    private final Set<b> f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p$a */
    public enum a {
        UNKNOWN("unknown"),
        BACKGROUND("background"),
        FOREGROUND(DownloadService.KEY_FOREGROUND),
        VISIBLE(TJAdUnitConstants.String.VISIBLE);

        private final String f;

        a(String str) {
            this.f = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p$b */
    public interface b {
        void a(a aVar);
    }

    public C1737p(Context context, Gy gy) {
        this(new Aa(context, gy));
    }

    private a d() {
        a aVar = a.UNKNOWN;
        if (!this.a.isEmpty()) {
            return a.VISIBLE;
        }
        if (this.d) {
            return a.FOREGROUND;
        }
        return !this.b.isEmpty() ? a.BACKGROUND : aVar;
    }

    private void e() {
        Iterator<b> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(this.c);
        }
    }

    private void f() {
        a aVarD = d();
        if (this.c != aVarD) {
            this.c = aVarD;
            e();
        }
    }

    public void a() {
        this.e.b(this);
        this.e.a();
        if (this.c == a.FOREGROUND || this.c == a.VISIBLE) {
            this.c = a.BACKGROUND;
        }
    }

    public void b(b bVar) {
        this.f.remove(bVar);
    }

    public void c() {
        this.e.b();
        this.d = this.e.a(this);
        f();
    }

    C1737p(Aa aa) {
        this.a = new HashSet();
        this.b = new HashSet();
        this.c = a.UNKNOWN;
        this.d = false;
        this.f = new CopyOnWriteArraySet();
        this.e = aa;
    }

    public a b() {
        return this.c;
    }

    public void b(int i) {
        this.b.add(Integer.valueOf(i));
        this.a.remove(Integer.valueOf(i));
        f();
    }

    public void c(int i) {
        this.a.add(Integer.valueOf(i));
        this.b.remove(Integer.valueOf(i));
        f();
    }

    public a a(b bVar) {
        if (bVar != null) {
            this.f.add(bVar);
        }
        return this.c;
    }

    public void a(int i) {
        this.a.remove(Integer.valueOf(i));
        f();
    }

    @Override // com.yandex.metrica.impl.ob.Aa.a
    public void a(boolean z) {
        if (z != this.d) {
            this.d = z;
            f();
        }
    }
}
