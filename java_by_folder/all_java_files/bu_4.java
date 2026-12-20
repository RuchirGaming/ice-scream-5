package com.inmobi.media;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeVideoAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bu extends bh {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public Map<String, Object> G;
    private boolean H;
    List<bh> z;

    /* JADX INFO: compiled from: NativeVideoAsset.java */
    static class a extends bi {
        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, bq bqVar) {
            super(i, i2, i3, i4, i5, i6, i7, i8, "none", "straight", "#ff000000", "#00000000", bqVar);
        }
    }

    public bu(String str, String str2, bi biVar, da daVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<bt> list, JSONObject jSONObject, boolean z6) {
        super(str, str2, "VIDEO", biVar);
        this.e = daVar;
        this.i = (byte) 2;
        this.A = z;
        this.B = z2;
        this.C = z3;
        this.D = z4;
        this.z = new ArrayList();
        this.H = z6;
        if (daVar != null) {
            this.r = daVar.a();
            List<bt> listD = daVar.d();
            Map<String, String> map = null;
            if (list != null) {
                for (bt btVar : list) {
                    if (!"OMID_VIEWABILITY".equals(btVar.d)) {
                        listD.add(btVar);
                    } else {
                        map = btVar.e;
                        if (!TextUtils.isEmpty(btVar.b)) {
                            listD.add(btVar);
                        }
                    }
                }
            }
            for (bt btVar2 : listD) {
                if ("OMID_VIEWABILITY".equals(btVar2.d)) {
                    btVar2.e = map;
                }
            }
            if (!listD.isEmpty()) {
                a(listD);
            }
        }
        if (jSONObject != null) {
            this.f = jSONObject;
        }
        this.v.put("placementType", (byte) 0);
        this.v.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        this.v.put(TJAdUnitConstants.String.VISIBLE, Boolean.FALSE);
        this.v.put("seekPosition", 0);
        this.v.put("didStartPlaying", Boolean.FALSE);
        this.v.put("didPause", Boolean.FALSE);
        this.v.put("didCompleteQ1", Boolean.FALSE);
        this.v.put("didCompleteQ2", Boolean.FALSE);
        this.v.put("didCompleteQ3", Boolean.FALSE);
        this.v.put("didCompleteQ4", Boolean.FALSE);
        this.v.put("didRequestFullScreen", Boolean.FALSE);
        this.v.put("isFullScreen", Boolean.FALSE);
        this.v.put("didImpressionFire", Boolean.FALSE);
        this.v.put("mapViewabilityParams", new HashMap());
        this.v.put("didSignalVideoCompleted", Boolean.FALSE);
        this.v.put("shouldAutoPlay", Boolean.valueOf(z5));
        this.v.put("lastMediaVolume", 0);
        this.v.put("currentMediaVolume", 0);
        this.v.put("didQ4Fire", Boolean.FALSE);
    }

    public final boolean a() {
        if (this.H) {
            return this.A && !gu.e();
        }
        return this.A;
    }

    public final void a(bu buVar) {
        this.v.putAll(buVar.v);
        this.G.putAll(buVar.G);
        this.u = buVar.u;
    }

    public final da b() {
        if (this.e == null) {
            return null;
        }
        return (da) this.e;
    }
}
