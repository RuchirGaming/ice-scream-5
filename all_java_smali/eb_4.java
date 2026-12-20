package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import java.util.List;

/* JADX INFO: compiled from: OpenMeasurement.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class eb {

    /* JADX INFO: compiled from: OpenMeasurement.java */
    public static class a {
        public static final eb a = new ec();
    }

    public AdSessionContext a(WebView webView, String str) {
        return null;
    }

    public AdSessionContext a(List<VerificationScriptResource> list, String str) {
        return null;
    }

    public abstract void a(Context context, ez ezVar);

    public abstract boolean a();
}
