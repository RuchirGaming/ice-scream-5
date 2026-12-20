package com.inmobi.media;

import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.environment.TokenConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: GetSignalsWorker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class x extends ag<byte[]> {
    private final WeakReference<r> a;
    private bd b;
    private final long c;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(byte[] bArr) {
        byte[] bArr2 = bArr;
        r rVar = this.a.get();
        if (rVar == null) {
            return;
        }
        if (this.b != null) {
            rVar.b = (byte) 3;
        }
        r.a aVarP = rVar.p();
        if (aVarP == null) {
            return;
        }
        bd bdVar = this.b;
        if (bdVar != null) {
            rVar.a(bdVar.b, this.c);
            aVarP.b(new InMobiAdRequestStatus(this.b.a.getStatusCode()));
            return;
        }
        if (bArr2 != null) {
            long j = this.c;
            rVar.m = false;
            HashMap map = new HashMap();
            map.put("adType", rVar.k());
            map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
            map.put("networkType", hi.b());
            rVar.c("AdGetSignalsSucceeded", map);
            aVarP.a(bArr2);
            return;
        }
        rVar.b = (byte) 3;
        rVar.a(13, this.c);
        aVarP.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    }

    x(r rVar, long j) {
        super(rVar, (byte) 2);
        this.a = new WeakReference<>(rVar);
        this.c = j;
    }

    @Override // com.inmobi.media.t
    public final void b() {
        r.a aVarP;
        super.b();
        r rVar = this.a.get();
        if (rVar == null || (aVarP = rVar.p()) == null) {
            return;
        }
        aVarP.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
    }

    @Override // com.inmobi.media.t
    public final void a() {
        r rVar = this.a.get();
        if (rVar == null || rVar.n == null) {
            b(null);
            return;
        }
        if (rVar.p() == null) {
            b(null);
            return;
        }
        try {
            bw bwVar = rVar.n;
            bwVar.b = new bx(bwVar.a);
            bz bzVarC = bwVar.b.a.C();
            HashMap map = new HashMap();
            map.put("h-user-agent", gu.i());
            bzVarC.c(map);
            bzVarC.a();
            if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
                throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (byte) 9);
            }
            if (bzVarC.t) {
                b(bzVarC.g().getBytes());
                return;
            }
            throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), Ascii.NAK);
        } catch (bd e) {
            this.b = e;
            b(null);
        }
    }
}
