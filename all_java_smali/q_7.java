package com.inmobi.media;

import android.os.SystemClock;
import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: AdFetcherTask.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class q extends ag<ap> {
    private final WeakReference<r> a;
    private bd b;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(ap apVar) {
        ap apVar2 = apVar;
        r rVar = this.a.get();
        if (rVar == null) {
            return;
        }
        rVar.f((byte) 0);
        if (this.b != null) {
            rVar.a(rVar.i(), this.b.a, this.b.b);
            return;
        }
        if (apVar2 == null) {
            rVar.a(rVar.i(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
            return;
        }
        if (apVar2.c()) {
            rVar.a(apVar2);
            return;
        }
        if (rVar.l || rVar.h() == null || rVar.j() != 1) {
            return;
        }
        rVar.p = apVar2;
        rVar.v = rVar.p.d();
        r.a aVarP = rVar.p();
        if (aVarP != null) {
            aVarP.a(rVar.o, apVar2);
        }
    }

    q(r rVar) {
        super(rVar, (byte) 0);
        this.a = new WeakReference<>(rVar);
    }

    @Override // com.inmobi.media.t
    public final void b() {
        super.b();
        r rVar = this.a.get();
        if (rVar == null) {
            return;
        }
        rVar.a(rVar.i(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (byte) 56);
    }

    @Override // com.inmobi.media.t
    public final void a() {
        r rVar = this.a.get();
        if (rVar == null) {
            this.b = new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
            b(null);
            return;
        }
        boolean z = true;
        if (!((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
            rVar.e = System.currentTimeMillis();
            try {
                aq aqVarR = rVar.r();
                bz bzVarC = rVar.C();
                Integer numW = rVar.w();
                if (numW != null) {
                    if (SystemClock.elapsedRealtime() - aqVarR.c >= numW.intValue() * 1000) {
                        z = false;
                    }
                    if (z) {
                        throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), Ascii.DLE);
                    }
                }
                aq.a(bzVarC);
                aqVarR.c = SystemClock.elapsedRealtime();
                ca caVarA = new by(bzVarC).a();
                if (caVarA == null) {
                    HashMap map = new HashMap();
                    map.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 7);
                    aqVarR.a(map);
                    throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 0);
                }
                if (caVarA.a.a == null) {
                    b(aqVarR.a(caVarA, bzVarC.e));
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put(IronSourceConstants.EVENTS_ERROR_CODE, String.valueOf(caVarA.a.a.a));
                aqVarR.a(map2);
                throw new bd(caVarA.b, (byte) 0);
            } catch (bd e) {
                String str = r.a;
                this.b = e;
                b(null);
                return;
            }
        }
        ha.a((byte) 1, r.a, "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
        this.b = new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (byte) 9);
        b(null);
    }
}
