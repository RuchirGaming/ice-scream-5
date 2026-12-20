package com.inmobi.media;

import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NativeLoadMarkupInContainerNative.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ad extends ag<Byte> {
    private final WeakReference<ac> a;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(Byte b) {
        Byte b2 = b;
        ac acVar = this.a.get();
        if (acVar == null) {
            return;
        }
        if (b2.byteValue() == 0) {
            if (2 == acVar.j()) {
                acVar.b = (byte) 4;
                h hVarS = acVar.s();
                n nVarM = acVar.M();
                r.a aVarP = acVar.p();
                if (!(hVarS instanceof k)) {
                    if (aVarP != null) {
                        String str = ac.x;
                        aVarP.a(acVar, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                        return;
                    }
                    return;
                }
                k kVar = (k) hVarS;
                kVar.t = nVarM;
                kVar.u = acVar.h;
                acVar.I();
                if (aVarP != null) {
                    String str2 = ac.x;
                    acVar.c(aVarP);
                    return;
                }
                return;
            }
            return;
        }
        acVar.a(new WeakReference<>(acVar.p()), b2.byteValue(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    }

    ad(ac acVar) {
        super(acVar, (byte) 6);
        this.a = new WeakReference<>(acVar);
    }

    @Override // com.inmobi.media.t
    public final void b() {
        r.a aVarP;
        super.b();
        ac acVar = this.a.get();
        if (acVar == null || (aVarP = acVar.p()) == null) {
            return;
        }
        aVarP.a(acVar, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
    }

    @Override // com.inmobi.media.t
    public final void a() {
        ac acVar = this.a.get();
        if (acVar == null) {
            b(Byte.valueOf(Ascii.CR));
        } else {
            b(Byte.valueOf(acVar.e(acVar.p())));
        }
    }
}
