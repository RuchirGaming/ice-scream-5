package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class bd implements be {
    private final Context a;
    private final bg c;
    private final String d;
    private final dr f;
    private final en g;
    private ba h;
    private ay i;
    private boolean j;
    private int k;
    private boolean l;
    private boolean m;
    private final b b = new b(Looper.getMainLooper());
    private final List<a> e = new ArrayList();

    bd(Context context, hg hgVar, dr drVar, bg bgVar, String str) {
        this.a = context;
        this.c = bgVar;
        this.f = drVar;
        this.d = str;
        this.g = new en(context, hgVar);
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void a(aa aaVar, List<bw> list) {
        this.f.a(aaVar);
        this.e.clear();
        this.k = 0;
        this.j = false;
        this.l = false;
        this.m = false;
        b();
        a(list);
    }

    private synchronized void a(List<bw> list) {
        for (bw bwVar : list) {
            this.e.add(new a(bwVar.b(), bwVar.a(), bwVar.c()));
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void a() {
        if (am.a().a(this.a) && !kk.a(this.e) && d() && !this.b.hasMessages(2)) {
            this.b.sendMessage(Message.obtain(this.b, 2, new WeakReference(this)));
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void b() {
        this.b.removeMessages(2);
        this.b.removeMessages(1);
        Iterator<a> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d() {
        return this.e.size() > 0;
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final synchronized void c() {
        Integer.valueOf(this.e.size());
        if (this.i != null) {
            this.i.a();
        }
        b();
        kc.b bVarC = kc.b.IMPRESSION_TRACKING_SUCCESS;
        ArrayList arrayList = new ArrayList();
        this.m = false;
        for (a aVar : this.e) {
            as asVarA = a(aVar);
            a(aVar, asVarA);
            if (c(asVarA)) {
                arrayList.add(aVar);
                bVarC = asVarA.c();
                b(asVarA.d());
            }
        }
        if (!arrayList.isEmpty()) {
            this.e.removeAll(arrayList);
            if (this.e.isEmpty()) {
                a(bVarC);
            }
        }
        a();
    }

    private synchronized void a(a aVar, as asVar) {
        b(aVar, asVar);
        if (!this.m && !c(asVar)) {
            this.f.b(asVar);
            this.m = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(a aVar, as asVar) {
        if (c(asVar)) {
            this.g.a(aVar.a);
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
        map.put("failure_tracked", Boolean.valueOf(this.j));
        this.f.a(bVar, map);
        if (this.h != null) {
            this.h.a();
        }
    }

    final synchronized void a(as asVar) {
        int i = this.k + 1;
        this.k = i;
        if (i == 20) {
            this.f.a(asVar);
            this.j = true;
        }
    }

    final synchronized void b(kc.b bVar) {
        if (!this.l) {
            this.f.a(bVar);
            kq.a("Ad binding successful", new Object[0]);
            this.l = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final void a(ba baVar) {
        this.h = baVar;
    }

    @Override // com.yandex.mobile.ads.impl.be
    public final void a(ay ayVar) {
        this.i = ayVar;
    }

    static class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            bd bdVar;
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                bd bdVar2 = (bd) ((WeakReference) pair.first).get();
                if (bdVar2 != null) {
                    a aVar = (a) pair.second;
                    String unused = bdVar2.d;
                    as asVarA = bdVar2.a(aVar);
                    bdVar2.b(aVar, asVarA);
                    if (bd.c(asVarA)) {
                        bdVar2.e.remove(aVar);
                        if (bdVar2.e.isEmpty()) {
                            bdVar2.a(asVarA.c());
                            return;
                        }
                        return;
                    }
                    aVar.d = null;
                    bdVar2.a();
                    return;
                }
                return;
            }
            if (i == 2 && (bdVar = (bd) ((WeakReference) message.obj).get()) != null) {
                Integer.valueOf(bdVar.e.size());
                String unused2 = bdVar.d;
                int size = bdVar.e.size();
                for (int i2 = 0; i2 < size; i2++) {
                    a aVar2 = (a) bdVar.e.get(i2);
                    as asVarA2 = bdVar.a(aVar2);
                    if (bd.c(asVarA2)) {
                        if (aVar2.d == null) {
                            aVar2.d = Long.valueOf(SystemClock.elapsedRealtime());
                        }
                        if (SystemClock.elapsedRealtime() - aVar2.d.longValue() >= aVar2.b) {
                            bdVar.b.sendMessage(Message.obtain(bdVar.b, 1, new Pair(new WeakReference(bdVar), aVar2)));
                        }
                        bdVar.b(asVarA2.d());
                    } else {
                        aVar2.d = null;
                        bdVar.a(asVarA2);
                    }
                }
                if (bdVar.d()) {
                    bdVar.b.sendMessageDelayed(Message.obtain(bdVar.b, 2, new WeakReference(bdVar)), 200L);
                }
            }
        }
    }

    static class a {
        String a;
        long b;
        int c;
        Long d;

        a(String str, long j, int i) {
            this.a = str;
            this.b = j;
            this.c = i;
        }
    }
}
