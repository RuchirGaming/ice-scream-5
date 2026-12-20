package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UnifiedIDServiceCallback.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iu implements ge<JSONObject> {
    iv a;
    Set<InMobiUnifiedIdInterface> b;

    @Override // com.inmobi.media.ge
    public final /* synthetic */ void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        synchronized (it.class) {
            if (this.a.a.get()) {
                return;
            }
            it.d();
            ir.a(is.a(jSONObject2, ir.a()));
            JSONObject jSONObjectC = is.c(ir.a());
            for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.b) {
                if (jSONObjectC == null) {
                    is.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                } else {
                    is.a(inMobiUnifiedIdInterface, jSONObjectC, null);
                }
            }
            this.b.clear();
        }
    }

    public iu(iv ivVar, Set<InMobiUnifiedIdInterface> set) {
        this.a = ivVar;
        this.b = set;
    }

    @Override // com.inmobi.media.ge
    public final void a(gg ggVar) {
        synchronized (it.class) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ggVar.a));
            gr.a().a("UnifiedIdNetworkResponseFailure", map);
            if (this.a.a.get()) {
                return;
            }
            it.d();
            a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033 A[Catch: all -> 0x0056, JSONException -> 0x0058, Merged into TryCatch #0 {all -> 0x0056, JSONException -> 0x0058, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:12:0x0033, B:13:0x0039, B:15:0x003f, B:22:0x0059), top: B:27:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[Catch: all -> 0x0056, JSONException -> 0x0058, LOOP:0: B:13:0x0039->B:15:0x003f, LOOP_END, Merged into TryCatch #0 {all -> 0x0056, JSONException -> 0x0058, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:12:0x0033, B:13:0x0039, B:15:0x003f, B:22:0x0059), top: B:27:0x000b }, TRY_LEAVE] */
    private void a() {
        Iterator<InMobiUnifiedIdInterface> it;
        JSONObject jSONObjectC = is.c(ir.a());
        try {
            if (jSONObjectC != null) {
                if (jSONObjectC.has("ufids") && jSONObjectC.getJSONArray("ufids").length() > 0) {
                    Iterator<InMobiUnifiedIdInterface> it2 = this.b.iterator();
                    while (it2.hasNext()) {
                        is.a(it2.next(), jSONObjectC, null);
                    }
                } else {
                    it = this.b.iterator();
                    while (it.hasNext()) {
                        is.a(it.next(), null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
                    }
                }
            } else {
                it = this.b.iterator();
                while (it.hasNext()) {
                    is.a(it.next(), null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } finally {
            this.b.clear();
        }
    }
}
