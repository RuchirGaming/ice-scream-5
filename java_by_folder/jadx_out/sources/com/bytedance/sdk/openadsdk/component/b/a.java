package com.bytedance.sdk.openadsdk.component.b;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ag;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FeedAdManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private static volatile a a;
    private final o b = n.f();

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    private a() {
    }

    public void a(final Context context, final AdSlot adSlot, final TTAdNative.FeedAdListener feedAdListener) {
        this.b.a(adSlot, null, 5, new o.a() { // from class: com.bytedance.sdk.openadsdk.component.b.a.1
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                feedAdListener.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.b() != null && !aVar.b().isEmpty()) {
                    List<i> listB = aVar.b();
                    ArrayList arrayList = new ArrayList(listB.size());
                    for (i iVar : listB) {
                        if (iVar.af()) {
                            arrayList.add(new c(context, iVar, 5, adSlot));
                        }
                        if (i.e(iVar) && iVar.B() != null && iVar.B().h() != null) {
                            if (n.h().b(String.valueOf(ag.d(iVar.S()))) && n.h().A()) {
                                com.bytedance.sdk.openadsdk.core.video.e.c.a(new com.bytedance.sdk.openadsdk.k.f.b().a(iVar.B().h()).a(204800).b(iVar.B().k()));
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        feedAdListener.onFeedAdLoad(arrayList);
                        return;
                    } else {
                        feedAdListener.onError(-4, f.a(-4));
                        return;
                    }
                }
                feedAdListener.onError(-3, f.a(-3));
            }
        });
    }

    public void a(final Context context, AdSlot adSlot, final TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        this.b.a(adSlot, null, 9, new o.a() { // from class: com.bytedance.sdk.openadsdk.component.b.a.2
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                drawFeedAdListener.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar.b() != null && !aVar.b().isEmpty()) {
                    List<i> listB = aVar.b();
                    ArrayList arrayList = new ArrayList(listB.size());
                    for (i iVar : listB) {
                        if (iVar.af()) {
                            arrayList.add(new b(context, iVar, 9));
                        }
                        if (i.e(iVar) && iVar.B() != null && iVar.B().h() != null) {
                            if (n.h().b(String.valueOf(ag.d(iVar.S()))) && n.h().A()) {
                                com.bytedance.sdk.openadsdk.core.video.e.c.a(new com.bytedance.sdk.openadsdk.k.f.b().a(iVar.B().h()).a(512000).b(iVar.B().k()));
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        drawFeedAdListener.onDrawFeedAdLoad(arrayList);
                        return;
                    } else {
                        drawFeedAdListener.onError(-4, f.a(-4));
                        return;
                    }
                }
                drawFeedAdListener.onError(-3, f.a(-3));
            }
        });
    }
}
