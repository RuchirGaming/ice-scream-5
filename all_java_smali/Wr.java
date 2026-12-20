package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wr {
    private static final EnumSet<b> a = EnumSet.of(b.HAS_FROM_PLAY_SERVICES, b.HAS_FROM_RECEIVER_ONLY, b.RECEIVER);
    private static final EnumSet<b> b = EnumSet.of(b.HAS_FROM_PLAY_SERVICES, b.HAS_FROM_RECEIVER_ONLY, b.WAIT_FOR_RECEIVER_ONLY);
    private final Set<Yr> c;
    private Xr d;
    private Xr e;
    private volatile C1382bs f;
    private final Mj g;
    private b h;

    public interface a {
        void a(Xr xr, Rr rr);
    }

    public enum b {
        EMPTY,
        RECEIVER,
        WAIT_FOR_RECEIVER_ONLY,
        HAS_FROM_PLAY_SERVICES,
        HAS_FROM_RECEIVER_ONLY
    }

    public Wr() {
        this(Ba.g().r());
    }

    private b c() {
        int i = Vr.a[this.h.ordinal()];
        if (i != 1) {
            return i != 3 ? this.h : b.HAS_FROM_RECEIVER_ONLY;
        }
        return b.RECEIVER;
    }

    public synchronized void a(Xr xr) {
        if (!b.contains(this.h)) {
            this.e = xr;
            this.g.a(xr).a();
            a(b(xr));
            a(this.f);
        }
    }

    public synchronized void b(Yr yr) {
        this.c.remove(yr);
    }

    Wr(Mj mj) {
        this.c = new HashSet();
        this.g = mj;
        String strE = mj.e();
        if (!TextUtils.isEmpty(strE)) {
            this.d = new Xr(strE, 0L, 0L);
        }
        this.e = this.g.d();
        this.h = b.values()[this.g.b(b.EMPTY.ordinal())];
        this.f = b();
    }

    private b b(Xr xr) {
        int i = Vr.a[this.h.ordinal()];
        if (i == 1) {
            return xr == null ? b.WAIT_FOR_RECEIVER_ONLY : b.HAS_FROM_PLAY_SERVICES;
        }
        if (i != 2) {
            return this.h;
        }
        return xr == null ? b.HAS_FROM_RECEIVER_ONLY : b.HAS_FROM_PLAY_SERVICES;
    }

    private C1382bs b() {
        int i = Vr.a[this.h.ordinal()];
        if (i == 4) {
            return new C1382bs(this.e, Rr.GPL);
        }
        if (i != 5) {
            return null;
        }
        return new C1382bs(this.d, Rr.BROADCAST);
    }

    @Deprecated
    public synchronized void a(String str) {
        if (!a.contains(this.h) && !TextUtils.isEmpty(str)) {
            this.d = new Xr(str, 0L, 0L);
            this.g.e(str).a();
            a(c());
            a(this.f);
        }
    }

    public C1382bs a() {
        return this.f;
    }

    public synchronized void a(Yr yr) {
        this.c.add(yr);
        a(this.f, yr);
    }

    private void a(b bVar) {
        if (bVar != this.h) {
            this.h = bVar;
            this.g.e(bVar.ordinal()).a();
            this.f = b();
        }
    }

    private synchronized void a(C1382bs c1382bs) {
        Iterator<Yr> it = this.c.iterator();
        while (it.hasNext()) {
            a(c1382bs, it.next());
        }
    }

    private void a(C1382bs c1382bs, Yr yr) {
        Xr xr;
        if (c1382bs == null || (xr = c1382bs.a) == null) {
            return;
        }
        yr.a(xr, c1382bs.b);
    }
}
