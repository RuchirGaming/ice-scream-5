package com.bytedance.sdk.openadsdk.component.a;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.q;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: BannerAdManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    private static volatile b a;
    private WeakReference<Context> b;
    private final o c = n.f();

    /* JADX INFO: compiled from: BannerAdManager.java */
    public interface a {
        void a();

        void a(com.bytedance.sdk.openadsdk.component.a.a aVar);
    }

    private b(Context context) {
        this.b = new WeakReference<>(context);
    }

    private void b(Context context) {
        this.b = new WeakReference<>(context);
    }

    public static b a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        } else {
            a.b(context);
        }
        return a;
    }

    void a(AdSlot adSlot, final a aVar) {
        this.c.a(adSlot, null, 1, new o.a() { // from class: com.bytedance.sdk.openadsdk.component.a.b.1
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                q.b("BannerAdManager", str + "  " + i);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar2) {
                if (aVar2.b() == null || aVar2.b().isEmpty()) {
                    return;
                }
                i iVar = aVar2.b().get(0);
                if (iVar.af()) {
                    b.this.a(iVar, aVar);
                    return;
                }
                q.b("BannerAdManager", "Banner ad parsing failed/ad is empty");
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }
        });
    }

    public void a(final AdSlot adSlot, final TTAdNative.BannerAdListener bannerAdListener) {
        this.c.a(adSlot, null, 1, new o.a() { // from class: com.bytedance.sdk.openadsdk.component.a.b.2
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                bannerAdListener.onError(i, str);
                q.b("BannerAdManager", str + " " + i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.b() != null && !aVar.b().isEmpty()) {
                    i iVar = aVar.b().get(0);
                    if (iVar.af()) {
                        b.this.a(iVar, new a() { // from class: com.bytedance.sdk.openadsdk.component.a.b.2.1
                            @Override // com.bytedance.sdk.openadsdk.component.a.b.a
                            public void a(com.bytedance.sdk.openadsdk.component.a.a aVar2) {
                                if (b.this.b.get() != null) {
                                    bannerAdListener.onBannerAdLoad(new e((Context) b.this.b.get(), aVar2, adSlot));
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.component.a.b.a
                            public void a() {
                                bannerAdListener.onError(-5, f.a(-5));
                            }
                        });
                        return;
                    } else {
                        q.b("BannerAdManager", "Banner ad parsing failed");
                        bannerAdListener.onError(-4, f.a(-4));
                        return;
                    }
                }
                q.b("BannerAdManager", "Banner ad parsing failed/ad is empty");
                bannerAdListener.onError(-4, f.a(-4));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final i iVar, final a aVar) {
        com.bytedance.sdk.openadsdk.j.e.c().h().a(iVar.H().get(0).a(), new com.bytedance.sdk.openadsdk.j.b() { // from class: com.bytedance.sdk.openadsdk.component.a.b.3
            @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.core.m.a
            public void a(m<Bitmap> mVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
            public void b() {
            }

            @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
            public void a(com.bytedance.sdk.adnet.b.d.c cVar, boolean z) {
                if (cVar != null && cVar.a() != null) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(new com.bytedance.sdk.openadsdk.component.a.a(cVar.a(), iVar));
                        return;
                    }
                    return;
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.core.m.a
            public void b(m<Bitmap> mVar) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        });
    }
}
