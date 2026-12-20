package com.fyber.inneractive.sdk.i;

import android.content.Context;
import com.fyber.inneractive.sdk.d.q;
import com.fyber.inneractive.sdk.d.r;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a extends i {
    private com.fyber.inneractive.sdk.player.d c;

    @Override // com.fyber.inneractive.sdk.i.i
    public final void a(com.fyber.inneractive.sdk.player.b.a aVar) {
    }

    public a(com.fyber.inneractive.sdk.player.g gVar) {
        this.c = (com.fyber.inneractive.sdk.player.d) gVar.d;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final com.fyber.inneractive.sdk.player.e.e a(Context context) {
        if (this.b == null) {
            this.b = new com.fyber.inneractive.sdk.player.e.d(context);
        }
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final com.fyber.inneractive.sdk.player.b.b a(InneractiveAdSpot inneractiveAdSpot, q qVar) {
        if (this.a == null) {
            Object selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
            this.a = new com.fyber.inneractive.sdk.player.b.g(this.c, (com.fyber.inneractive.sdk.player.e.d) this.b, com.fyber.inneractive.sdk.config.a.a(inneractiveAdSpot.getAdContent().e().p), qVar.i(), selectedUnitController instanceof r ? ((r) selectedUnitController).isOverlayOutside() : false);
        }
        return this.a;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final boolean a() {
        return this.c.p();
    }
}
