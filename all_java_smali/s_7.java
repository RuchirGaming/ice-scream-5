package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuctionCloseWorker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class s extends ag<InMobiAdRequestStatus> {
    private final WeakReference<r> a;
    private final JSONObject b;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        r.a aVarP;
        InMobiAdRequestStatus inMobiAdRequestStatus2 = inMobiAdRequestStatus;
        r rVar = this.a.get();
        if (rVar == null || (aVarP = rVar.p()) == null) {
            return;
        }
        if (inMobiAdRequestStatus2 != null) {
            aVarP.a(inMobiAdRequestStatus2);
        } else {
            rVar.b = (byte) 2;
            rVar.b(aVarP);
        }
    }

    s(r rVar, JSONObject jSONObject) {
        super(rVar, (byte) 4);
        this.a = new WeakReference<>(rVar);
        this.b = jSONObject;
    }

    @Override // com.inmobi.media.t
    public final void b() {
        r.a aVarP;
        super.b();
        r rVar = this.a.get();
        if (rVar == null || (aVarP = rVar.p()) == null) {
            return;
        }
        aVarP.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
    }

    @Override // com.inmobi.media.t
    public final void a() throws Throwable {
        r rVar = this.a.get();
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if (rVar == null || rVar.p == null) {
            b(inMobiAdRequestStatus);
            return;
        }
        try {
            rVar.p.a(this.b, rVar.c);
            b(null);
        } catch (Exception unused) {
            String str = r.a;
            b(inMobiAdRequestStatus);
        }
    }
}
