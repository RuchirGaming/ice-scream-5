package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: OmidServiceJsFetcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dx {
    private static final String a = dx.class.getSimpleName();

    public static void a(final ez.f fVar) {
        String str = fVar.url;
        final int i = fVar.maxRetries;
        final int i2 = fVar.retryInterval;
        if (str == null) {
            return;
        }
        final gh ghVar = new gh("GET", str);
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        ghVar.w = false;
        ghVar.q = false;
        ghVar.a(map);
        new Thread(new Runnable() { // from class: com.inmobi.media.dx.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (dx.b(fVar)) {
                    int i3 = 0;
                    while (i3 <= i) {
                        String unused = dx.a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        gi giVarA = new gk(ghVar).a();
                        try {
                            ic.a().a(ghVar.h());
                            ic.a().b(giVarA.d());
                            ic.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        } catch (Exception unused2) {
                            String unused3 = dx.a;
                        }
                        Context contextC = gu.c();
                        if (giVarA.a()) {
                            String unused4 = dx.a;
                            i3++;
                            if (i3 > i) {
                                return;
                            }
                            try {
                                Thread.sleep(i2 * 1000);
                            } catch (InterruptedException unused5) {
                                String unused6 = dx.a;
                            }
                        } else if (contextC != null) {
                            hd hdVar = new hd(contextC, "omid_js_store");
                            List<String> list = giVarA.c.get("Content-Encoding");
                            if (list != null && list.get(0).equals("gzip")) {
                                String unused7 = dx.a;
                                byte[] bArrA = hb.a(giVarA.c());
                                if (bArrA != null) {
                                    try {
                                        hdVar.b("omid_js_string", new String(bArrA, C.UTF8_NAME));
                                        String unused8 = dx.a;
                                        return;
                                    } catch (UnsupportedEncodingException unused9) {
                                        String unused10 = dx.a;
                                        String unused11 = dx.a;
                                        return;
                                    }
                                }
                                return;
                            }
                            hdVar.b("omid_js_string", giVarA.b());
                            String unused12 = dx.a;
                            return;
                        }
                    }
                }
            }
        }).start();
    }

    static /* synthetic */ boolean b(ez.f fVar) {
        Context contextC = gu.c();
        if (contextC != null) {
            return (System.currentTimeMillis() / 1000) - new hd(contextC, "omid_js_store").a() > fVar.expiry;
        }
        return false;
    }
}
