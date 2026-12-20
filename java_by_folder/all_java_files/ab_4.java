package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoadWithResponseWorker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ab extends ag<ap> {
    private final WeakReference<bw> a;
    private byte[] b;
    private long c;
    private byte d;
    private String e;

    @Override // com.inmobi.media.ag
    final /* synthetic */ void a(ap apVar) {
        ap apVar2 = apVar;
        bw bwVar = this.a.get();
        if (bwVar != null) {
            if (apVar2 == null) {
                if (this.d != 0) {
                    HashMap map = new HashMap();
                    map.put(IronSourceConstants.EVENTS_ERROR_CODE, Byte.valueOf(this.d));
                    map.put(IronSourceConstants.EVENTS_ERROR_REASON, this.e);
                    bwVar.a.b((Map<String, Object>) map);
                }
                bwVar.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 0);
                return;
            }
            bwVar.a.c(apVar2);
        }
    }

    ab(r rVar, bw bwVar, byte[] bArr, long j) {
        super(rVar, (byte) 3);
        this.d = (byte) 0;
        this.e = null;
        this.a = new WeakReference<>(bwVar);
        this.b = bArr;
        this.c = j;
    }

    @Override // com.inmobi.media.t
    public final void b() {
        super.b();
        bw bwVar = this.a.get();
        if (bwVar != null) {
            bwVar.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (byte) 40);
        }
    }

    @Override // com.inmobi.media.t
    public final void a() {
        bw bwVar = this.a.get();
        if (bwVar == null) {
            b(null);
            return;
        }
        byte[] bArr = this.b;
        gi giVar = new gi();
        giVar.b(bArr);
        try {
            JSONObject jSONObject = new JSONObject(new ca(null, giVar).a.b());
            if (this.c == jSONObject.getLong("placementId")) {
                b(bwVar.a.r().a(jSONObject, (co) null));
            } else {
                ha.a((byte) 1, "InMobi", "Placement Id of Request and response doesn't match");
                this.d = (byte) 46;
                throw new bd(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.d);
            }
        } catch (bd unused) {
            c();
        } catch (JSONException e) {
            this.e = e.getMessage();
            c();
        }
    }

    private void c() {
        String str = r.a;
        this.d = (byte) 1;
        b(null);
    }
}
