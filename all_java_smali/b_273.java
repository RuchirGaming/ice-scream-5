package com.applovin.impl.mediation.a;

import android.view.View;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends a {
    private b(b bVar, com.applovin.impl.mediation.g gVar) {
        super(bVar.I(), bVar.H(), gVar, bVar.b);
    }

    public b(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        super(jSONObject, jSONObject2, null, kVar);
    }

    public boolean A() {
        return B() >= 0;
    }

    public long B() {
        long jB = b("ad_refresh_ms", -1L);
        return jB >= 0 ? jB : a("ad_refresh_ms", ((Long) this.b.a(com.applovin.impl.sdk.c.a.m)).longValue());
    }

    public boolean C() {
        return b("proe", (Boolean) this.b.a(com.applovin.impl.sdk.c.a.J)).booleanValue();
    }

    public long D() {
        return Utils.parseColor(b("bg_color", (String) null));
    }

    @Override // com.applovin.impl.mediation.a.a
    public a a(com.applovin.impl.mediation.g gVar) {
        return new b(this, gVar);
    }

    public int q() {
        int iB = b("ad_view_width", -2);
        if (iB != -2) {
            return iB;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public int r() {
        int iB = b("ad_view_height", -2);
        if (iB != -2) {
            return iB;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public View s() {
        if (!d() || this.a == null) {
            return null;
        }
        View viewA = this.a.a();
        if (viewA != null) {
            return viewA;
        }
        throw new IllegalStateException("Ad-view based ad is missing an ad view");
    }

    public long t() {
        return b("viewability_imp_delay_ms", ((Long) this.b.a(com.applovin.impl.sdk.c.b.bC)).longValue());
    }

    public int u() {
        com.applovin.impl.sdk.c.b<Integer> bVar;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            bVar = com.applovin.impl.sdk.c.b.bD;
        } else if (format == MaxAdFormat.MREC) {
            bVar = com.applovin.impl.sdk.c.b.bF;
        } else {
            bVar = format == MaxAdFormat.LEADER ? com.applovin.impl.sdk.c.b.bH : null;
        }
        if (bVar != null) {
            return b("viewability_min_width", ((Integer) this.b.a(bVar)).intValue());
        }
        return 0;
    }

    public int v() {
        com.applovin.impl.sdk.c.b<Integer> bVar;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            bVar = com.applovin.impl.sdk.c.b.bE;
        } else if (format == MaxAdFormat.MREC) {
            bVar = com.applovin.impl.sdk.c.b.bG;
        } else {
            bVar = format == MaxAdFormat.LEADER ? com.applovin.impl.sdk.c.b.bI : null;
        }
        if (bVar != null) {
            return b("viewability_min_height", ((Integer) this.b.a(bVar)).intValue());
        }
        return 0;
    }

    public float w() {
        return a("viewability_min_alpha", ((Float) this.b.a(com.applovin.impl.sdk.c.a.bJ)).floatValue() / 100.0f);
    }

    public int x() {
        return b("viewability_min_pixels", -1);
    }

    public boolean y() {
        return x() >= 0;
    }

    public long z() {
        return b("viewability_timer_min_visible_ms", ((Long) this.b.a(com.applovin.impl.sdk.c.a.bK)).longValue());
    }
}
