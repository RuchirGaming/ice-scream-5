package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.utils.ag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InteractionManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class m {
    private final com.bytedance.sdk.openadsdk.core.e.i a;
    private com.a.a.a.a.a.c b;
    private final Context c;
    private final TTNativeAd d;
    private List<View> e = new ArrayList();
    private String f;
    private TTNativeAd.AdInteractionListener g;
    private long h;

    public m(Context context, TTNativeAd tTNativeAd, com.bytedance.sdk.openadsdk.core.e.i iVar, String str) {
        this.f = "embeded_ad";
        this.d = tTNativeAd;
        this.a = iVar;
        this.c = context;
        this.f = str;
        if (iVar.D() == 4) {
            this.b = com.a.a.a.a.a.d.a(this.c, this.a, this.f);
        }
    }

    public void a(View view, int i) {
        TTNativeAd.AdInteractionListener adInteractionListener = this.g;
        if (adInteractionListener != null) {
            adInteractionListener.onAdCreativeClick(view, this.d);
        }
    }

    public void a(final ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final TTNativeAd.AdInteractionListener adInteractionListener) {
        this.g = adInteractionListener;
        this.e = list;
        com.bytedance.sdk.openadsdk.d.e.a(this.a);
        EmptyView emptyViewA = a(viewGroup);
        if (emptyViewA == null) {
            emptyViewA = new EmptyView(this.c, viewGroup);
            viewGroup.addView(emptyViewA);
        }
        emptyViewA.a();
        emptyViewA.setRefClickViews(list2);
        emptyViewA.setRefCreativeViews(list3);
        Context context = this.c;
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.a;
        String str = this.f;
        com.bytedance.sdk.openadsdk.core.b.b bVar = new com.bytedance.sdk.openadsdk.core.b.b(context, iVar, str, ag.a(str));
        bVar.a(viewGroup);
        bVar.b(view);
        bVar.a(this.b);
        bVar.a(this.d);
        bVar.a(new com.bytedance.sdk.openadsdk.core.b.b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.1
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view2, int i) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdClicked(view2, m.this.d);
                }
            }
        });
        Context context2 = this.c;
        com.bytedance.sdk.openadsdk.core.e.i iVar2 = this.a;
        String str2 = this.f;
        com.bytedance.sdk.openadsdk.core.b.a aVar = new com.bytedance.sdk.openadsdk.core.b.a(context2, iVar2, str2, ag.a(str2));
        aVar.a(viewGroup);
        aVar.b(view);
        aVar.a(this.b);
        aVar.a(this.d);
        aVar.a(new com.bytedance.sdk.openadsdk.core.b.b.a() { // from class: com.bytedance.sdk.openadsdk.core.m.2
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view2, int i) {
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdCreativeClick(view2, m.this.d);
                }
            }
        });
        emptyViewA.a(list2, bVar);
        emptyViewA.a(list3, aVar);
        emptyViewA.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.m.3
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (!z) {
                    com.bytedance.sdk.openadsdk.d.e.a((System.currentTimeMillis() - m.this.h) + "", m.this.a, m.this.f);
                    m.this.h = 0L;
                    return;
                }
                m.this.h = System.currentTimeMillis();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                if (m.this.h > 0) {
                    com.bytedance.sdk.openadsdk.d.e.a((System.currentTimeMillis() - m.this.h) + "", m.this.a, m.this.f);
                    m.this.h = 0L;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view2) {
                m.this.h = System.currentTimeMillis();
                HashMap map = new HashMap();
                if (m.this.e != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (View view3 : m.this.e) {
                        if (view3 != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("width", view3.getWidth());
                                jSONObject.put("height", view3.getHeight());
                                jSONObject.put("alpha", view3.getAlpha());
                            } catch (Throwable unused) {
                            }
                            jSONArray.put(jSONObject);
                        }
                    }
                    map.put("image_view", jSONArray.toString());
                }
                if (viewGroup != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("width", viewGroup.getWidth());
                        jSONObject2.put("height", viewGroup.getHeight());
                        jSONObject2.put("alpha", viewGroup.getAlpha());
                    } catch (Throwable unused2) {
                    }
                    map.put("root_view", jSONObject2.toString());
                }
                com.bytedance.sdk.openadsdk.d.e.a(m.this.c, m.this.a, m.this.f, map);
                TTNativeAd.AdInteractionListener adInteractionListener2 = adInteractionListener;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onAdShow(m.this.d);
                }
                if (m.this.a.Y()) {
                    ag.a(m.this.a, view2);
                }
            }
        });
        emptyViewA.setNeedCheckingShow(true);
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
