package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class bc implements be {
    private final Context a;
    private final bg c;
    private final String d;
    private final dr g;
    private final en h;
    private ba i;
    private ay j;
    private boolean k;
    private int l;
    private boolean m;
    private boolean n;
    private final b b = new b(Looper.getMainLooper());
    private final List<a> e = new ArrayList();
    private final List<a> f = new ArrayList();

    bc(Context context, hg hgVar, dr drVar, bg bgVar, String str) {
        this.a = context;
        this.c = bgVar;
        this.g = drVar;
        this.d = str;
        this.h = new en(context, hgVar);
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void a(aa aaVar, List<bw> list) {
        this.g.a(aaVar);
        this.f.clear();
        this.l = 0;
        this.k = false;
        this.m = false;
        this.n = false;
        b();
        a(list);
    }

    private synchronized void a(List<bw> list) {
        for (bw bwVar : list) {
            this.f.add(new a(bwVar.b(), bwVar.a(), bwVar.c()));
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void a() {
        if (am.a().a(this.a) && !kk.a(this.f) && d()) {
            this.b.sendMessage(Message.obtain(this.b, 2, new WeakReference(this)));
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void b() {
        this.b.removeMessages(2);
        this.b.removeMessages(1);
        this.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d() {
        return this.f.size() > this.e.size();
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void c() {
        Integer.valueOf(this.f.size());
        if (this.j != null) {
            this.j.a();
        }
        b();
        kc.b bVarC = kc.b.IMPRESSION_TRACKING_SUCCESS;
        ArrayList arrayList = new ArrayList();
        this.n = false;
        for (a aVar : this.f) {
            as asVarA = a(aVar);
            a(aVar, asVarA);
            if (c(asVarA)) {
                arrayList.add(aVar);
                bVarC = asVarA.c();
                b(asVarA.d());
            }
        }
        if (!arrayList.isEmpty()) {
            this.f.removeAll(arrayList);
            if (this.f.isEmpty()) {
                a(bVarC);
            }
        }
        a();
    }

    private synchronized void a(a aVar, as asVar) {
        b(aVar, asVar);
        if (!this.n && !c(asVar)) {
            this.g.b(asVar);
            this.n = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(a aVar, as asVar) {
        if (c(asVar)) {
            this.h.a(aVar.a);
        } else {
            a(asVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(as asVar) {
        return asVar.b() == as.a.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public as a(a aVar) {
        as asVarA = this.c.a(aVar.c);
        asVarA.b().a();
        return asVarA;
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void a(Intent intent, boolean z) {
        Boolean.valueOf(z);
        String action = intent.getAction();
        byte b2 = -1;
        int iHashCode = action.hashCode();
        if (iHashCode != -2128145023) {
            if (iHashCode != -1454123155) {
                if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                    b2 = 2;
                }
            } else if (action.equals("android.intent.action.SCREEN_ON")) {
                b2 = 1;
            }
        } else if (action.equals("android.intent.action.SCREEN_OFF")) {
            b2 = 0;
        }
        if (b2 == 0) {
            b();
            return;
        }
        if ((b2 == 1 || b2 == 2) && z) {
            a();
        }
    }

    final synchronized void a(kc.b bVar) {
        HashMap map = new HashMap();
        map.put("failure_tracked", Boolean.valueOf(this.k));
        this.g.a(bVar, map);
        if (this.i != null) {
            this.i.a();
        }
    }

    final synchronized void a(as asVar) {
        int i = this.l + 1;
        this.l = i;
        if (i == 20) {
            this.g.a(asVar);
            this.k = true;
        }
    }

    final synchronized void b(kc.b bVar) {
        if (!this.m) {
            this.g.a(bVar);
            kq.a("Ad binding successful", new Object[0]);
            this.m = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final void a(ba baVar) {
        this.i = baVar;
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final void a(ay ayVar) {
        this.j = ayVar;
    }

    private static class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            bc bcVar;
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                bc bcVar2 = (bc) ((WeakReference) pair.first).get();
                if (bcVar2 != null) {
                    a aVar = (a) pair.second;
                    String unused = bcVar2.d;
                    bcVar2.e.remove(aVar);
                    as asVarA = bcVar2.a(aVar);
                    bcVar2.b(aVar, asVarA);
                    if (bc.c(asVarA)) {
                        bcVar2.f.remove(aVar);
                        if (bcVar2.f.isEmpty()) {
                            bcVar2.a(asVarA.c());
                            return;
                        }
                        return;
                    }
                    bcVar2.a();
                    return;
                }
                return;
            }
            if (i == 2 && (bcVar = (bc) ((WeakReference) message.obj).get()) != null) {
                Integer.valueOf(bcVar.f.size());
                String unused2 = bcVar.d;
                int size = bcVar.f.size();
                for (int i2 = 0; i2 < size; i2++) {
                    a aVar2 = (a) bcVar.f.get(i2);
                    if (!bcVar.e.contains(aVar2)) {
                        as asVarA2 = bcVar.a(aVar2);
                        if (bc.c(asVarA2)) {
                            bcVar.b.sendMessageDelayed(Message.obtain(bcVar.b, 1, new Pair(new WeakReference(bcVar), aVar2)), aVar2.b);
                            bcVar.e.add(aVar2);
                            bcVar.b(asVarA2.d());
                        } else {
                            bcVar.a(asVarA2);
                        }
                    }
                }
                if (bcVar.d()) {
                    bcVar.b.sendMessageDelayed(Message.obtain(bcVar.b, 2, new WeakReference(bcVar)), 300L);
                }
            }
        }
    }

    static class a {
        String a;
        long b;
        int c;

        a(String str, long j, int i) {
            this.a = str;
            this.b = j;
            this.c = i;
        }
    }
}
