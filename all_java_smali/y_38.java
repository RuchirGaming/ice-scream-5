package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: IntLoadMarkupInContainerNative.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class y extends ag<Boolean> {
    private final WeakReference<z> a;
    private final WeakReference<r.a> b;
    private byte c;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(Boolean bool) {
        r.a aVar;
        Boolean bool2 = bool;
        z zVar = this.a.get();
        if (zVar == null || (aVar = this.b.get()) == null) {
            return;
        }
        if (bool2.booleanValue()) {
            h hVarS = zVar.s();
            n nVarM = zVar.M();
            if (nVarM != null) {
                if (hVarS instanceof k) {
                    k kVar = (k) hVarS;
                    kVar.t = nVarM;
                    kVar.u = zVar.h;
                } else {
                    zVar.b(aVar, (byte) 84);
                    return;
                }
            }
            zVar.i(aVar);
            return;
        }
        byte b = this.c;
        if (b != 0) {
            zVar.a(this.b, b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        } else {
            zVar.b(aVar, (byte) 85);
        }
    }

    y(z zVar, r.a aVar) {
        super(zVar, (byte) 5);
        this.a = new WeakReference<>(zVar);
        this.b = new WeakReference<>(aVar);
    }

    @Override // com.inmobi.media.t
    public final void b() {
        super.b();
        z zVar = this.a.get();
        if (zVar == null || this.b.get() == null) {
            return;
        }
        zVar.a(this.b, (byte) 40, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
    }

    @Override // com.inmobi.media.t
    public final void a() {
        z zVar = this.a.get();
        if (zVar == null) {
            b(Boolean.FALSE);
            return;
        }
        r.a aVar = this.b.get();
        if (aVar == null) {
            b(Boolean.FALSE);
            return;
        }
        ai aiVarU = zVar.u();
        if ((aiVarU == null || aiVarU.a(zVar.c.a(zVar.k()).timeToLive)) ? false : true) {
            byte bE = zVar.e(aVar);
            this.c = bE;
            b(Boolean.valueOf(bE == 0));
            return;
        }
        b(Boolean.FALSE);
    }
}
