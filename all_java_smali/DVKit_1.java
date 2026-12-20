package com.fyber.inneractive.sdk.dv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.k;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class DVKit extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        IAlog.b("DVKit: onReceive in package: %s", k.a(context.getApplicationContext()));
        com.fyber.inneractive.sdk.c.c.a.a.a(com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_MOBILE_ADS, new com.fyber.inneractive.sdk.c.c.b() { // from class: com.fyber.inneractive.sdk.dv.DVKit.1
            @Override // com.fyber.inneractive.sdk.c.c.b
            public final com.fyber.inneractive.sdk.j.b a() {
                return new d();
            }

            @Override // com.fyber.inneractive.sdk.c.c.b
            public final /* synthetic */ com.fyber.inneractive.sdk.e.a b() {
                return new b();
            }
        });
        com.fyber.inneractive.sdk.c.d.b.a.a(new com.fyber.inneractive.sdk.c.d.a() { // from class: com.fyber.inneractive.sdk.dv.DVKit.2
            @Override // com.fyber.inneractive.sdk.c.d.a
            public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
                return IAConfigManager.d() != null && (inneractiveAdSpot.getAdContent() instanceof a);
            }

            @Override // com.fyber.inneractive.sdk.c.d.a
            public final com.fyber.inneractive.sdk.e.c b(InneractiveAdSpot inneractiveAdSpot) {
                InneractiveAdRequest inneractiveAdRequestG = inneractiveAdSpot.getAdContent().g();
                if (inneractiveAdRequestG == null) {
                    return null;
                }
                inneractiveAdRequestG.getAllowFullscreen();
                return null;
            }
        });
        com.fyber.inneractive.sdk.c.b.C0086b.a.a(new com.fyber.inneractive.sdk.c.b.a() { // from class: com.fyber.inneractive.sdk.dv.DVKit.3
            @Override // com.fyber.inneractive.sdk.c.b.a
            public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
                return DVKit.a(inneractiveAdSpot);
            }

            @Override // com.fyber.inneractive.sdk.c.b.a
            public final com.fyber.inneractive.sdk.e.b a() {
                return new com.fyber.inneractive.sdk.dv.a.b();
            }
        });
    }

    static /* synthetic */ boolean a(InneractiveAdSpot inneractiveAdSpot) {
        return inneractiveAdSpot.getAdContent() != null && (inneractiveAdSpot.getAdContent() instanceof a);
    }
}
