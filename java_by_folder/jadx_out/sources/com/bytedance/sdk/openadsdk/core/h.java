package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.ag;

/* JADX INFO: compiled from: H5AdInteractionManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class h {
    private final Context a;
    private final com.bytedance.sdk.openadsdk.core.e.i b;
    private com.a.a.a.a.a.c c;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.e d;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.d e;
    private View f;
    private String g;

    public h(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, View view) {
        this.g = "rewarded_video";
        this.b = iVar;
        this.a = context;
        this.f = view;
        this.g = ag.b(ag.c(iVar.S()));
        if (this.b.D() == 4) {
            this.c = com.a.a.a.a.a.d.a(this.a, this.b, this.g);
        }
        String str = this.g;
        com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.e(context, iVar, str, ag.a(str));
        this.d = eVar;
        eVar.a(this.f);
        this.d.a(this.c);
        String str2 = this.g;
        com.bytedance.sdk.openadsdk.core.nativeexpress.d dVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.d(context, iVar, str2, ag.a(str2));
        this.e = dVar;
        dVar.a(this.f);
        this.e.a(this.c);
    }

    public void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.d dVar;
        if (i == -1 || gVar == null) {
            return;
        }
        int i2 = gVar.a;
        int i3 = gVar.b;
        int i4 = gVar.c;
        int i5 = gVar.d;
        if (i != 1) {
            if (i == 2 && (dVar = this.e) != null) {
                dVar.a(gVar);
                this.e.a(this.f, i2, i3, i4, i5);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar = this.d;
        if (eVar != null) {
            eVar.a(gVar);
            this.d.a(this.f, i2, i3, i4, i5);
        }
    }
}
