package com.fyber.inneractive.sdk.player;

import android.content.Context;
import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e {
    public static final com.fyber.inneractive.sdk.player.b.f a(Context context, s sVar) {
        boolean zA;
        com.fyber.inneractive.sdk.player.b.d dVar;
        if (sVar != null) {
            try {
                zA = ((com.fyber.inneractive.sdk.config.a.a.f) sVar.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("use_fmp_cache_mechanism", false);
            } catch (Throwable th) {
                if (IAlog.a <= 3) {
                    IAlog.b("Failed creating exo player", new Object[0]);
                    th.printStackTrace();
                }
                dVar = null;
            }
        } else {
            zA = false;
        }
        dVar = new com.fyber.inneractive.sdk.player.b.d(context, zA, sVar);
        return dVar == null ? new com.fyber.inneractive.sdk.player.b.a(context) : dVar;
    }
}
