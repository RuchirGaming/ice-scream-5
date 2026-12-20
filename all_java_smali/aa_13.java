package com.fyber.inneractive.sdk.h;

import android.os.Build;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class aa {
    final InneractiveAdRequest a;
    final com.fyber.inneractive.sdk.l.c b;
    Map<String, String> c;

    public aa(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.l.c cVar) {
        this.a = inneractiveAdRequest;
        this.b = cVar;
    }

    final Map<String, String> a() {
        this.c = new HashMap();
        a("fromSDK", Boolean.toString(true));
        a("po", com.fyber.inneractive.sdk.config.f.c());
        a("secure", (com.fyber.inneractive.sdk.util.p.a() ^ true) || IAConfigManager.l() ? "1" : "0");
        a("spotid", this.a.getSpotId());
        String strK = com.fyber.inneractive.sdk.config.f.k();
        if (strK == null) {
            strK = this.a.getSelectedUnitConfig() == null ? null : this.a.getSelectedUnitConfig().a();
        }
        a("uid", strK);
        if (TextUtils.isEmpty(this.a.getMediationVersion())) {
            a("med", this.a.getMediationName());
        } else {
            a("med", String.format("%s_%s", this.a.getMediationName(), this.a.getMediationVersion()));
        }
        a(InneractiveMediationDefs.GENDER_FEMALE, Integer.toString(372));
        List<Integer> listB = this.b.b();
        if (!listB.isEmpty()) {
            a("protocols", com.fyber.inneractive.sdk.util.l.b(",", listB));
        }
        List<String> listC = this.b.c();
        if (!listC.isEmpty()) {
            a("mimes", com.fyber.inneractive.sdk.util.l.a(",", listC));
        }
        List<Integer> listA = this.b.a();
        if (!listA.isEmpty()) {
            a("api", com.fyber.inneractive.sdk.util.l.b(",", listA));
        }
        a("a", Integer.toString(this.a.getUserParams().getAge()));
        InneractiveUserConfig.Gender gender = this.a.getUserParams().getGender();
        if (InneractiveUserConfig.Gender.MALE.equals(gender)) {
            a("g", InneractiveMediationDefs.GENDER_MALE);
        } else if (InneractiveUserConfig.Gender.FEMALE.equals(gender)) {
            a("g", InneractiveMediationDefs.GENDER_FEMALE);
        }
        a("zip", this.a.getUserParams().getZipCode());
        a("k", this.a.getKeywords());
        a("t", Long.toString(System.currentTimeMillis()));
        a("v", this.b.a("2.2.0"));
        Boolean boolH = this.b.h();
        if (boolH != null) {
            a("gdpr_privacy_consent", boolH.booleanValue() ? "1" : "0");
        }
        String strD = com.fyber.inneractive.sdk.config.f.d();
        String str = com.fyber.inneractive.sdk.config.l.b() ? "amazonId" : "aaid";
        if (TextUtils.isEmpty(strD)) {
            strD = com.fyber.inneractive.sdk.config.l.a();
        }
        a(str, strD);
        a("dnt", Boolean.toString(com.fyber.inneractive.sdk.config.l.c()));
        a("dml", this.b.s());
        int iY = this.b.y();
        int iZ = this.b.z();
        if (iY > 0 && iZ > 0) {
            a("w", Integer.toString(iY));
            a("h", Integer.toString(iZ));
        }
        int iA = this.b.A();
        a("o", iA == 1 ? TtmlNode.TAG_P : iA == 2 ? "l" : "u");
        if (this.b.k()) {
            a("lg", this.b.l() + "," + this.b.m());
            a("hacc", this.b.n());
            a("vacc", this.b.o());
            a("tacc", this.b.p());
        }
        a("ciso", this.b.q());
        a("os", Constants.JAVASCRIPT_INTERFACE_NAME);
        a("mcc", this.b.u());
        a("mnc", this.b.t());
        a("nt", this.b.r());
        a("crn", this.b.v());
        a("lng", this.b.w());
        List<String> listX = this.b.x();
        if (listX != null && !listX.isEmpty()) {
            a("in_lng", com.fyber.inneractive.sdk.util.l.a(",", listX));
        }
        a("bid", this.b.d());
        a("appv", this.b.e());
        a("gdpr_consent_data", com.fyber.inneractive.sdk.util.l.p() == null ? null : IAConfigManager.g().b);
        a("us_privacy", com.fyber.inneractive.sdk.util.l.p() != null ? IAConfigManager.g().e : null);
        a("mute_video", Boolean.toString(this.a.getMuteVideo()));
        a("osv", Build.VERSION.RELEASE);
        HashMap map = new HashMap();
        this.b.a(map, this.a.getSpotId());
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (String) entry.getValue());
        }
        return this.c;
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.c.put(str, str2);
    }
}
