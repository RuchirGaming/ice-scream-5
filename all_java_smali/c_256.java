package com.bytedance.sdk.openadsdk.component.reward;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FullScreenVideoLoadManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    private static volatile c a;
    private Context b;
    private AtomicBoolean d = new AtomicBoolean(false);
    private List<a> e = Collections.synchronizedList(new ArrayList());
    private final BroadcastReceiver f = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || t.c(c.this.b) == 0) {
                return;
            }
            Iterator it = c.this.e.iterator();
            while (it.hasNext()) {
                final a aVar = (a) it.next();
                com.bytedance.sdk.openadsdk.l.e.a(new com.bytedance.sdk.openadsdk.l.g("FullScreen_downloadVideo") { // from class: com.bytedance.sdk.openadsdk.component.reward.c.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        aVar.run();
                    }
                }, 1);
                it.remove();
            }
        }
    };
    private final o c = n.f();

    public static c a(Context context) {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c(context);
                }
            }
        }
        return a;
    }

    private c(Context context) {
        this.b = context == null ? n.a() : context.getApplicationContext();
        c();
    }

    public void a() {
        try {
            com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).a();
        } catch (Throwable unused) {
        }
    }

    public void b() {
        AdSlot adSlotB = com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).b();
        if (adSlotB == null || TextUtils.isEmpty(adSlotB.getCodeId()) || com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).c(adSlotB.getCodeId()) != null) {
            return;
        }
        b(adSlotB);
    }

    public void a(AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).b(adSlot);
    }

    public void a(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        q.b("FullScreenVideoLoadManager", "load full screen video: " + String.valueOf(adSlot));
        q.b("bidding", "load full video: BidAdm->MD5->" + com.bytedance.sdk.openadsdk.k.g.b.a(adSlot.getBidAdm()));
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).a(adSlot);
        a(adSlot, false, fullScreenVideoAdListener);
    }

    public void b(AdSlot adSlot) {
        if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
            q.b("bidding", "preload not request bidding ：BidAdm->MD5->" + com.bytedance.sdk.openadsdk.k.g.b.a(adSlot.getBidAdm()));
            return;
        }
        q.b("FullScreenVideoLoadManager", "preload full screen video: " + String.valueOf(adSlot));
        a(adSlot, true, null);
    }

    private void a(AdSlot adSlot, boolean z, final TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        if (z) {
            b(adSlot, true, fullScreenVideoAdListener);
            return;
        }
        final com.bytedance.sdk.openadsdk.core.e.i iVarC = com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).c(adSlot.getCodeId());
        if (iVarC != null) {
            j jVar = new j(this.b, iVarC, adSlot);
            if (!iVarC.x()) {
                jVar.a(com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).a(iVarC));
            }
            com.bytedance.sdk.openadsdk.d.e.a(iVarC);
            if (fullScreenVideoAdListener != null) {
                fullScreenVideoAdListener.onFullScreenVideoAdLoad(jVar);
                if (!iVarC.x()) {
                    fullScreenVideoAdListener.onFullScreenVideoCached();
                }
            }
            com.bytedance.sdk.openadsdk.core.video.b.a.a().a(iVarC, new com.bytedance.sdk.openadsdk.core.video.b.a.InterfaceC0061a() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.1
                @Override // com.bytedance.sdk.openadsdk.core.video.b.a.InterfaceC0061a
                public void a(boolean z2) {
                    if (fullScreenVideoAdListener == null || !iVarC.x()) {
                        return;
                    }
                    fullScreenVideoAdListener.onFullScreenVideoCached();
                }
            });
            q.b("FullScreenVideoLoadManager", "get cache data success");
            q.b("bidding", "full video get cache data success");
            return;
        }
        b(adSlot, false, fullScreenVideoAdListener);
    }

    private void b(final AdSlot adSlot, final boolean z, final TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        q.b("bidding", "full video doNetwork , get new materials:BidAdm->MD5->" + com.bytedance.sdk.openadsdk.k.g.b.a(adSlot.getBidAdm()));
        com.bytedance.sdk.openadsdk.core.e.j jVar = new com.bytedance.sdk.openadsdk.core.e.j();
        jVar.c = z ? 2 : 1;
        if (n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            jVar.e = 2;
        }
        this.c.a(adSlot, jVar, 8, new o.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.2
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                if (z || (fullScreenVideoAdListener2 = fullScreenVideoAdListener) == null) {
                    return;
                }
                fullScreenVideoAdListener2.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener2;
                TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener3;
                if (aVar.b() != null && !aVar.b().isEmpty()) {
                    q.b("FullScreenVideoLoadManager", "get material data success isPreload=" + z);
                    final com.bytedance.sdk.openadsdk.core.e.i iVar = aVar.b().get(0);
                    try {
                        if (iVar.E() != null && !TextUtils.isEmpty(iVar.E().a())) {
                            String strA = iVar.E().a();
                            com.bytedance.sdk.openadsdk.j.c cVar = new com.bytedance.sdk.openadsdk.j.c(true);
                            cVar.a(adSlot.getCodeId());
                            cVar.a(8);
                            cVar.c(iVar.P());
                            cVar.d(iVar.S());
                            cVar.b(ag.h(iVar.S()));
                            com.bytedance.sdk.openadsdk.j.e.c().h().a(strA, cVar);
                        }
                    } catch (Throwable unused) {
                    }
                    final j jVar2 = new j(c.this.b, iVar, adSlot);
                    if (!z && (fullScreenVideoAdListener3 = fullScreenVideoAdListener) != null) {
                        fullScreenVideoAdListener3.onFullScreenVideoAdLoad(jVar2);
                    }
                    com.bytedance.sdk.openadsdk.core.video.b.a.a().a(iVar, new com.bytedance.sdk.openadsdk.core.video.b.a.InterfaceC0061a() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.2.1
                        @Override // com.bytedance.sdk.openadsdk.core.video.b.a.InterfaceC0061a
                        public void a(boolean z2) {
                            com.bytedance.sdk.openadsdk.core.e.i iVar2;
                            if (z || fullScreenVideoAdListener == null || (iVar2 = iVar) == null || !iVar2.x()) {
                                return;
                            }
                            fullScreenVideoAdListener.onFullScreenVideoCached();
                        }
                    });
                    if (z && !iVar.x() && n.h().q(adSlot.getCodeId()).d == 1) {
                        if (t.d(c.this.b)) {
                            return;
                        }
                        c cVar2 = c.this;
                        cVar2.a(cVar2.new a(iVar, adSlot));
                        return;
                    }
                    if (!iVar.x()) {
                        com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(iVar, new com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0054a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.2.2
                            @Override // com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0054a
                            public void a(boolean z2, Object obj) {
                                q.b("FullScreenVideoLoadManager", "download video file: " + z2 + ", preload: " + z);
                                if (z2) {
                                    jVar2.a(com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(iVar));
                                }
                                if (z) {
                                    if (z2) {
                                        com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(adSlot, iVar);
                                    }
                                } else {
                                    com.bytedance.sdk.openadsdk.d.e.a(iVar);
                                    if (!z2 || fullScreenVideoAdListener == null) {
                                        return;
                                    }
                                    fullScreenVideoAdListener.onFullScreenVideoCached();
                                }
                            }
                        });
                        return;
                    } else {
                        com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(adSlot, iVar);
                        return;
                    }
                }
                if (z || (fullScreenVideoAdListener2 = fullScreenVideoAdListener) == null) {
                    return;
                }
                fullScreenVideoAdListener2.onError(-3, com.bytedance.sdk.openadsdk.core.f.a(-3));
            }
        });
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).a(str);
    }

    public AdSlot b(String str) {
        return com.bytedance.sdk.openadsdk.component.reward.a.a(this.b).b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.e.size() >= 1) {
            this.e.remove(0);
        }
        this.e.add(aVar);
    }

    private void c() {
        if (this.d.get()) {
            return;
        }
        this.d.set(true);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            this.b.registerReceiver(this.f, intentFilter);
        } catch (Exception unused) {
        }
    }

    private void d() {
        if (this.d.get()) {
            this.d.set(false);
            try {
                this.b.unregisterReceiver(this.f);
            } catch (Exception unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        d();
    }

    /* JADX INFO: compiled from: FullScreenVideoLoadManager.java */
    private class a implements Runnable {
        com.bytedance.sdk.openadsdk.core.e.i a;
        AdSlot b;

        a(com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot) {
            this.a = iVar;
            this.b = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(this.a, new com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0054a<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.a.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.a.InterfaceC0054a
                public void a(boolean z, Object obj) {
                    if (z) {
                        com.bytedance.sdk.openadsdk.component.reward.a.a(c.this.b).a(a.this.b, a.this.a);
                    }
                }
            });
        }
    }
}
