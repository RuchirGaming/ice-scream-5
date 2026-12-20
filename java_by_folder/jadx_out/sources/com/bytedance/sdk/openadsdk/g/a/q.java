package com.bytedance.sdk.openadsdk.g.a;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsBridge2.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class q {
    static v a;
    private final a b;
    private final WebView c;
    private final j d;
    private o f;
    private final List<n> e = new ArrayList();
    private volatile boolean g = false;

    public static j a(WebView webView) {
        return new j(webView);
    }

    public q a(String str, e<?, ?> eVar) {
        return a(str, (String) null, eVar);
    }

    public q a(String str, String str2, e<?, ?> eVar) {
        a();
        this.b.g.a(str, eVar);
        o oVar = this.f;
        if (oVar != null) {
            oVar.a(str);
        }
        return this;
    }

    public q a(String str, d.b bVar) {
        return a(str, (String) null, bVar);
    }

    public q a(String str, String str2, d.b bVar) {
        a();
        this.b.g.a(str, bVar);
        o oVar = this.f;
        if (oVar != null) {
            oVar.a(str);
        }
        return this;
    }

    q(j jVar) {
        v vVar;
        this.d = jVar;
        u uVarA = (!jVar.h || (vVar = a) == null) ? null : vVar.a(jVar.k);
        if (jVar.a != null) {
            y yVar = new y();
            this.b = yVar;
            yVar.a(jVar, uVarA);
        } else {
            a aVar = jVar.b;
            this.b = aVar;
            aVar.a(jVar, uVarA);
        }
        this.c = jVar.a;
        this.e.add(jVar.j);
        i.a(jVar.f);
        x.a(jVar.g);
    }

    private void a() {
        if (this.g) {
            i.a(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }
}
