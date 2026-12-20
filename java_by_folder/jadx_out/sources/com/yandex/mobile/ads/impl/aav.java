package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.google.android.gms.ads.AdError;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class aav extends gn implements abs {
    private final abt a;
    private Map<String, String> b;
    protected final aa f;

    protected abstract void a(Context context);

    protected aav(Context context, aa aaVar) {
        super(context);
        this.f = aaVar;
        this.a = new abt(this);
        a(context);
    }

    @Override // com.yandex.mobile.ads.impl.gn, com.yandex.mobile.ads.impl.gi
    public final void d() {
        if (i()) {
            this.a.a();
        } else {
            super.d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.abs
    public final void b(int i, String str) {
        a(i, str);
        super.d();
    }

    @Override // com.yandex.mobile.ads.impl.gn, com.yandex.mobile.ads.impl.af
    protected String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.b());
        sb.append(i() ? go.c : "");
        return sb.toString();
    }

    protected final boolean i() {
        return "partner-code".equals(this.f.m());
    }

    protected void a(int i, String str) {
        if (TextUtils.isEmpty(str) || AdError.UNDEFINED_DOMAIN.equals(str)) {
            return;
        }
        HashMap map = new HashMap();
        this.b = map;
        map.put("test-tag", str);
    }

    public final Map<String, String> j() {
        Map<String, String> map = this.b;
        return map != null ? map : Collections.emptyMap();
    }

    @Override // com.yandex.mobile.ads.impl.gn
    public void setHtmlWebViewListener(gj gjVar) {
        super.setHtmlWebViewListener(gjVar);
        this.a.a(gjVar);
    }

    @Override // com.yandex.mobile.ads.impl.gn, com.yandex.mobile.ads.impl.af
    public final void g() {
        this.a.b();
        super.g();
    }

    public class a {
        final WeakReference<Context> a;

        @JavascriptInterface
        public final String getBannerInfo() {
            return "{\"isDelicate\": false}";
        }

        public a(Context context) {
            this.a = new WeakReference<>(context);
        }

        @JavascriptInterface
        public final void onAdRender(int i, String str) {
            aav.this.a.a(i, str);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        a("AdPerformActionsJSI");
        super.onConfigurationChanged(configuration);
    }
}
