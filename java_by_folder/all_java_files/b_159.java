package com.fyber.inneractive.sdk.j;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.t;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.h.j;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.k;
import com.fyber.inneractive.sdk.util.q;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class b {
    protected e a;
    String b;
    private j c;
    private boolean d = true;
    private boolean e = true;

    public abstract e a();

    public abstract void a(String str, t tVar) throws Exception;

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    protected b() {
    }

    public final void a(j jVar) {
        this.c = jVar;
        this.a = a();
    }

    public final e a(String str) throws Exception {
        long j;
        this.e = str != null;
        this.a.d = System.currentTimeMillis();
        ImpressionData impressionData = new ImpressionData();
        Map<String, String> mapA = this.c.a();
        String strA = a(mapA, com.fyber.inneractive.sdk.h.i.RETURNED_AD_TYPE);
        String strA2 = a(mapA, com.fyber.inneractive.sdk.h.i.ERROR_CODE);
        String strA3 = a(mapA, com.fyber.inneractive.sdk.h.i.SESSION_ID);
        String strA4 = a(mapA, com.fyber.inneractive.sdk.h.i.CONTENT_ID);
        String strA5 = a(mapA, com.fyber.inneractive.sdk.h.i.PUBLISHER_ID);
        String strA6 = a(mapA, com.fyber.inneractive.sdk.h.i.WIDTH);
        String strA7 = a(mapA, com.fyber.inneractive.sdk.h.i.HEIGHT);
        String strA8 = a(mapA, com.fyber.inneractive.sdk.h.i.SDK_IMPRESSION_URL);
        String strA9 = a(mapA, com.fyber.inneractive.sdk.h.i.SDK_CLICK_URL);
        String strA10 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_TIMEOUT);
        String strA11 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_COMPLETION_URL);
        this.b = a(mapA, com.fyber.inneractive.sdk.h.i.AD_UNIT_ID);
        String strA12 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_UNIT_TYPE);
        String strA13 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_UNIT_DISPLAY_TYPE);
        String strA14 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_NETWORK);
        String strA15 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_NETWORK_ID);
        String strA16 = a(mapA, com.fyber.inneractive.sdk.h.i.CREATIVE_ID);
        String strA17 = a(mapA, com.fyber.inneractive.sdk.h.i.AD_DOMAIN);
        String strA18 = a(mapA, com.fyber.inneractive.sdk.h.i.APP_BUNDLE);
        String strA19 = a(mapA, com.fyber.inneractive.sdk.h.i.CAMPAIGN_ID);
        String strA20 = a(mapA, com.fyber.inneractive.sdk.h.i.CPM_VALUE);
        String strA21 = a(mapA, com.fyber.inneractive.sdk.h.i.CPM_CURRENCY);
        impressionData.setCpmValue(strA20);
        impressionData.setCurrency(strA21);
        String strA22 = a(mapA, com.fyber.inneractive.sdk.h.i.BANNER_MRC_PERCENT);
        String strA23 = a(mapA, com.fyber.inneractive.sdk.h.i.BANNER_MRC_DURATION);
        String strA24 = a(mapA, com.fyber.inneractive.sdk.h.i.BANNER_MRC_IMPRESSION_URL);
        String strA25 = a(mapA, com.fyber.inneractive.sdk.h.i.INTERSTITIAL_SKIP_MODE);
        if (b()) {
            this.a.u = mapA;
        }
        e eVar = this.a;
        try {
            j = Long.parseLong(strA10);
        } catch (NumberFormatException unused) {
            j = 20;
        }
        eVar.c = j;
        eVar.b = eVar.d + TimeUnit.MINUTES.toMillis(j);
        impressionData.setImpressionId(strA3);
        impressionData.setDemandSource(strA14);
        this.a.e = strA4;
        this.a.f = strA5;
        this.a.k = strA2;
        this.a.C = strA18;
        if (!TextUtils.isEmpty(strA15)) {
            impressionData.setDemandId(Long.valueOf(strA15));
        }
        if (!TextUtils.isEmpty(strA)) {
            this.a.i = Integer.valueOf(strA).intValue();
        }
        if (!TextUtils.isEmpty(strA6)) {
            this.a.g = Integer.valueOf(strA6).intValue();
        }
        if (!TextUtils.isEmpty(strA7)) {
            this.a.h = Integer.valueOf(strA7).intValue();
        }
        this.a.n = strA8;
        this.a.o = strA9;
        this.a.t = strA11;
        this.a.p = this.b;
        this.a.q = strA12;
        try {
            this.a.r = UnitDisplayType.fromValue(strA13);
        } catch (IllegalArgumentException e) {
            if (!this.d) {
                throw e;
            }
            this.a.r = UnitDisplayType.INTERSTITIAL;
        }
        if (!TextUtils.isEmpty(strA16)) {
            impressionData.setCreativeId(strA16);
        }
        if (!TextUtils.isEmpty(strA17)) {
            impressionData.setAdvertiserDomain(strA17);
        }
        if (!TextUtils.isEmpty(strA19)) {
            impressionData.setCampaignId(strA19);
        }
        impressionData.setCountry(k.h());
        this.a.v = impressionData;
        this.a.x = q.a(strA22, 0);
        this.a.y = q.a(strA23);
        this.a.z = strA24;
        this.a.A = q.a(strA25, -1);
        String string = this.c.b().toString();
        this.a.j = string;
        t tVarA = com.fyber.inneractive.sdk.config.a.a(this.b);
        IAlog.b("%sGot unit config for unitId: %s from config manager", IAlog.a(this), this.b);
        IAlog.b("%s%s", IAlog.a(this), tVarA);
        if (tVarA != null || this.d) {
            if (this.e) {
                a(str, tVarA);
            } else if (c()) {
                h hVar = new h(string);
                if (hVar.a) {
                    String str2 = hVar.b;
                    if (str2 == null || TextUtils.isEmpty(str2.trim())) {
                        throw new Exception("empty ad content detected. failing fast.");
                    }
                    a(str2, tVarA);
                }
            } else {
                a(string, tVarA);
            }
        } else {
            this.a.l = "ErrorConfigurationMismatch";
        }
        return this.a;
    }

    private String a(Map<String, String> map, com.fyber.inneractive.sdk.h.i iVar) {
        String str = iVar.E;
        String str2 = map.get(str);
        IAlog.a("%s%s extracted from response header: %s", IAlog.a(this), str, str2);
        IAlog.a(IAlog.b, "%s %s : %s", "RESPONSE_HEADER", str, str2);
        return str2;
    }
}
