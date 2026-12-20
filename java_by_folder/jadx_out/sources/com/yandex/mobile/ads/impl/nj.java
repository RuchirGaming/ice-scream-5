package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.C;
import com.yandex.mobile.ads.impl.no;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class nj<T extends no> implements nm<T> {
    volatile nj<T>.b a;
    private final UUID c;
    private final np.b<T> d;
    private final ns e;
    private final HashMap<String, String> f;
    private final yb<ni> g;
    private final boolean h;
    private final int[] i;
    private final boolean j;
    private final nj<T>.d k;
    private final wu l;
    private final List<nh<T>> m;
    private final List<nh<T>> n;
    private int o;
    private np<T> p;
    private nh<T> q;
    private nh<T> r;
    private Looper s;
    private int t;
    private byte[] u;

    public static final class c extends Exception {
        /* synthetic */ c(UUID uuid, byte b) {
            this(uuid);
        }

        private c(UUID uuid) {
            super("Media does not support uuid: ".concat(String.valueOf(uuid)));
        }
    }

    public final void a(Handler handler, ni niVar) {
        this.g.a(handler, niVar);
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final void a() {
        int i = this.o;
        this.o = i + 1;
        if (i == 0) {
            byte b2 = 0;
            xu.b(this.p == null);
            this.p = this.d.a();
            new a(this, b2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final void b() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            xu.b(this.p);
            this.p = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final boolean a(nk nkVar) {
        if (this.u != null) {
            return true;
        }
        if (a(nkVar, this.c, true).isEmpty()) {
            if (nkVar.b != 1 || !nkVar.a(0).a(kv.b)) {
                return false;
            }
            ye.c("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.c);
        }
        String str = nkVar.a;
        if (str == null || C.CENC_TYPE_cenc.equals(str)) {
            return true;
        }
        return !(C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cbcs.equals(str) || C.CENC_TYPE_cens.equals(str)) || yw.a >= 25;
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final nl<T> a(Looper looper, int i) {
        a(looper);
        np npVar = (np) xu.b(this.p);
        if ((nq.class.equals(npVar.g()) && nq.a) || yw.a(this.i, i) == -1 || npVar.g() == null) {
            return null;
        }
        b(looper);
        if (this.q == null) {
            nh<T> nhVarA = a(Collections.emptyList(), true);
            this.m.add(nhVarA);
            this.q = nhVarA;
        }
        this.q.h();
        return this.q;
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final nl<T> a(Looper looper, nk nkVar) {
        List<nk.a> listA;
        a(looper);
        b(looper);
        nh<T> nhVarA = null;
        byte b2 = 0;
        if (this.u == null) {
            listA = a(nkVar, this.c, false);
            if (listA.isEmpty()) {
                final c cVar = new c(this.c, b2);
                this.g.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$nj$egTB8OhJfJhr-69BlvZQ_L7iQ9g
                    @Override // com.yandex.mobile.ads.impl.yb.a
                    public final void sendTo(Object obj) {
                        nj.c cVar2 = cVar;
                        ((ni) obj).l();
                    }
                });
                return new nn(new nl.a(cVar));
            }
        } else {
            listA = null;
        }
        if (!this.h) {
            nhVarA = this.r;
        } else {
            for (nh<T> nhVar : this.m) {
                if (yw.a(nhVar.a, listA)) {
                    nhVarA = nhVar;
                    break;
                }
            }
        }
        if (nhVarA == null) {
            nhVarA = a(listA, false);
            if (!this.h) {
                this.r = nhVarA;
            }
            this.m.add(nhVarA);
        }
        nhVarA.h();
        return nhVarA;
    }

    @Override // com.yandex.mobile.ads.impl.nm
    public final Class<T> b(nk nkVar) {
        if (a(nkVar)) {
            return ((np) xu.b(this.p)).g();
        }
        return null;
    }

    private void a(Looper looper) {
        Looper looper2 = this.s;
        xu.b(looper2 == null || looper2 == looper);
        this.s = looper;
    }

    private void b(Looper looper) {
        if (this.a == null) {
            this.a = new b(looper);
        }
    }

    private nh<T> a(List<nk.a> list, boolean z) {
        xu.b(this.p);
        return new nh<>(this.c, this.p, this.k, new nh.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$nj$y6zKRFs7rIGFzmJY6hSCU8qU3kc
            @Override // com.yandex.mobile.ads.impl.nh.b
            public final void onSessionReleased(nh nhVar) {
                this.f$0.a(nhVar);
            }
        }, list, this.t, this.j | z, z, this.u, this.f, this.e, (Looper) xu.b(this.s), this.g, this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(nh<T> nhVar) {
        this.m.remove(nhVar);
        if (this.q == nhVar) {
            this.q = null;
        }
        if (this.r == nhVar) {
            this.r = null;
        }
        if (this.n.size() > 1 && this.n.get(0) == nhVar) {
            this.n.get(1).a();
        }
        this.n.remove(nhVar);
    }

    private static List<nk.a> a(nk nkVar, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(nkVar.b);
        for (int i = 0; i < nkVar.b; i++) {
            nk.a aVarA = nkVar.a(i);
            if ((aVarA.a(uuid) || (kv.c.equals(uuid) && aVarA.a(kv.b))) && (aVarA.c != null || z)) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    private class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (nh nhVar : nj.this.m) {
                if (nhVar.a(bArr)) {
                    nhVar.a(message.what);
                    return;
                }
            }
        }
    }

    private class d implements nh.a<T> {
        final /* synthetic */ nj a;

        @Override // com.yandex.mobile.ads.impl.nh.a
        public final void a(nh<T> nhVar) {
            if (this.a.n.contains(nhVar)) {
                return;
            }
            this.a.n.add(nhVar);
            if (this.a.n.size() == 1) {
                nhVar.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.nh.a
        public final void a() {
            Iterator it = this.a.n.iterator();
            while (it.hasNext()) {
                ((nh) it.next()).b();
            }
            this.a.n.clear();
        }

        @Override // com.yandex.mobile.ads.impl.nh.a
        public final void a(Exception exc) {
            Iterator it = this.a.n.iterator();
            while (it.hasNext()) {
                ((nh) it.next()).a(exc);
            }
            this.a.n.clear();
        }
    }

    private class a {
        private a() {
        }

        /* synthetic */ a(nj njVar, byte b) {
            this();
        }
    }
}
