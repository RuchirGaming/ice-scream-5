package com.fyber.inneractive.sdk.i;

import android.content.Context;
import com.fyber.inneractive.sdk.d.o;
import com.fyber.inneractive.sdk.d.q;
import com.fyber.inneractive.sdk.d.r;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c extends i {
    private com.fyber.inneractive.sdk.player.d c;

    public c(com.fyber.inneractive.sdk.player.g gVar) {
        this.c = (com.fyber.inneractive.sdk.player.d) gVar.d;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final com.fyber.inneractive.sdk.player.e.e a(Context context) {
        if (this.b == null) {
            this.b = new com.fyber.inneractive.sdk.player.e.b(context);
        }
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final com.fyber.inneractive.sdk.player.b.b a(InneractiveAdSpot inneractiveAdSpot, q qVar) {
        if (this.a == null) {
            Object selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
            this.a = new com.fyber.inneractive.sdk.player.b.e(this.c, (com.fyber.inneractive.sdk.player.e.b) this.b, inneractiveAdSpot.getAdContent().h(), qVar.i(), selectedUnitController instanceof r ? ((r) selectedUnitController).isOverlayOutside() : false, inneractiveAdSpot instanceof o ? ((o) inneractiveAdSpot).a() : null, qVar.k());
        }
        return this.a;
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final boolean a() {
        return this.c.p();
    }

    @Override // com.fyber.inneractive.sdk.i.i
    public final void a(com.fyber.inneractive.sdk.player.b.a aVar) {
        com.fyber.inneractive.sdk.player.d dVar = this.c;
        if (dVar.l != null && !dVar.j) {
            dVar.m = aVar;
        } else {
            aVar.a();
        }
    }
}
