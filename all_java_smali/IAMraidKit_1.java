package com.fyber.inneractive.sdk.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class IAMraidKit extends BroadcastReceiver {
    private static final com.fyber.inneractive.sdk.util.r.a sProvider = new com.fyber.inneractive.sdk.util.r.a() { // from class: com.fyber.inneractive.sdk.mraid.IAMraidKit.1
        @Override // com.fyber.inneractive.sdk.util.r.a
        public final boolean a(String str) {
            return false;
        }

        @Override // com.fyber.inneractive.sdk.util.r.a
        public final com.fyber.inneractive.sdk.util.r.b a() {
            return com.fyber.inneractive.sdk.util.r.b.Mraid;
        }
    };

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        IAlog.b("IAMraidKit: onReceive in package: %s", com.fyber.inneractive.sdk.util.k.a(context.getApplicationContext()));
        IAConfigManager.a(sProvider);
        com.fyber.inneractive.sdk.c.c.b bVar = new com.fyber.inneractive.sdk.c.c.b() { // from class: com.fyber.inneractive.sdk.mraid.IAMraidKit.2
            @Override // com.fyber.inneractive.sdk.c.c.b
            public final com.fyber.inneractive.sdk.j.b a() {
                return new com.fyber.inneractive.sdk.j.c();
            }

            @Override // com.fyber.inneractive.sdk.c.c.b
            public final /* synthetic */ com.fyber.inneractive.sdk.e.a b() {
                return new com.fyber.inneractive.sdk.d.e();
            }
        };
        com.fyber.inneractive.sdk.c.c.a.a.a(com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_HTML, bVar);
        com.fyber.inneractive.sdk.c.c.a.a.a(com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_MRAID, bVar);
        com.fyber.inneractive.sdk.c.d.b.a.a(new com.fyber.inneractive.sdk.c.d.a() { // from class: com.fyber.inneractive.sdk.mraid.IAMraidKit.3
            @Override // com.fyber.inneractive.sdk.c.d.a
            public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
                return IAMraidKit.this.isMRaidSpotContent(inneractiveAdSpot);
            }

            @Override // com.fyber.inneractive.sdk.c.d.a
            public final com.fyber.inneractive.sdk.e.c b(InneractiveAdSpot inneractiveAdSpot) {
                return new com.fyber.inneractive.sdk.i.g();
            }
        });
        com.fyber.inneractive.sdk.c.b.C0086b.a.a(new com.fyber.inneractive.sdk.c.b.a() { // from class: com.fyber.inneractive.sdk.mraid.IAMraidKit.4
            @Override // com.fyber.inneractive.sdk.c.b.a
            public final boolean a(InneractiveAdSpot inneractiveAdSpot) {
                return IAMraidKit.this.isMRaidSpotContent(inneractiveAdSpot);
            }

            @Override // com.fyber.inneractive.sdk.c.b.a
            public final com.fyber.inneractive.sdk.e.b a() {
                return new com.fyber.inneractive.sdk.i.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMRaidSpotContent(InneractiveAdSpot inneractiveAdSpot) {
        return inneractiveAdSpot.getAdContent() != null && (inneractiveAdSpot.getAdContent() instanceof com.fyber.inneractive.sdk.d.m);
    }
}
