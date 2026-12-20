package com.inmobi.media;

import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: TokenManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cm {
    public static final String a = cm.class.getName();

    /* JADX INFO: compiled from: TokenManager.java */
    static class a {
        static final cm a = new cm();
    }

    public static cm a() {
        return a.a;
    }

    public static void a(int i, long j) {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", hi.b());
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        map.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "AB");
        gr.a().a("AdGetSignalsFailed", map);
    }
}
