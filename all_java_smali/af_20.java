package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.android.exoplayer2.C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class af extends WebView {
    Map<String, Object> c;
    public Integer d;

    protected void a_(Context context) {
    }

    protected String b() {
        return "";
    }

    protected af(Context context) {
        super(context);
        this.d = null;
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        if (kk.a(11)) {
            settings.setAllowContentAccess(false);
            if (kk.a(16)) {
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            }
        }
    }

    final void b_() {
        if (kk.a(11)) {
            getSettings().setDisplayZoomControls(false);
        }
    }

    public final void e() {
        fc.a((WebView) this);
        getClass().toString();
    }

    public final void f() {
        fc.b(this);
        getClass().toString();
    }

    public void g() {
        fo.a(this);
        Map<String, Object> map = this.c;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                removeJavascriptInterface(it.next());
            }
            this.c.clear();
        }
        destroy();
        getClass().toString();
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        super.addJavascriptInterface(obj, str);
        if (this.c == null) {
            this.c = new HashMap();
        }
        this.c.put(str, obj);
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (kk.a(11)) {
            super.removeJavascriptInterface(str);
        }
    }

    public final Object a(String str) {
        Map<String, Object> map = this.c;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public final void b(String str) {
        loadDataWithBaseURL("https://yandex.ru", str + b() + "<body style='margin:0; padding:0;'>", "text/html", C.UTF8_NAME, null);
    }
}
