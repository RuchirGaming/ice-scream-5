package com.inmobi.media;

import android.net.Uri;
import android.os.Build;
import com.inmobi.unification.sdk.model.ASRequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdNetworkRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bz extends gh {
    private static String z;
    public String a;
    public String b;
    public String c;
    public Map<String, String> d;
    public final co e;
    public ASRequestParams f;
    private ao y;
    private static final String x = bz.class.getSimpleName();
    private static Map<String, String> A = null;

    /* JADX WARN: Illegal instructions before constructor call */
    public bz(String str, hy hyVar, String str2, ao aoVar) {
        String str3 = z;
        String str4 = str3 == null ? str : str3;
        z = str4;
        super("POST", str4, a(str4), hyVar, a(z), false, "application/x-www-form-urlencoded");
        this.a = "json";
        this.y = aoVar;
        this.v = gu.f();
        this.i.putAll(hj.c());
        this.i.put("u-appIS", hh.a().b);
        this.i.put("client-request-id", this.y.n());
        if (str2 != null) {
            this.i.put("u-appcache", str2);
        }
        this.i.put("sdk-flavor", "row");
        this.e = new co();
    }

    private static boolean a(String str) {
        if (str == null) {
            return true;
        }
        Uri uri = Uri.parse(str);
        return "http".equals(uri.getScheme()) || !"https".equals(uri.getScheme());
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    @Override // com.inmobi.media.gh
    public final void a() {
        ih ihVarA;
        String strD;
        boolean zA;
        super.a();
        String strA = is.a();
        if (strA != null) {
            this.i.put("ufid", strA);
        }
        this.i.put("format", this.a);
        this.i.put("adtype", this.b);
        this.i.putAll(ib.a().d());
        Map<String, String> map = this.i;
        ib ibVarA = ib.a();
        HashMap map2 = new HashMap();
        String str = "DENIED";
        if (ib.c() && ibVarA.e()) {
            str = "AUTHORISED";
        }
        map2.put("loc-consent-status", str.toLowerCase(Locale.ENGLISH));
        map.putAll(map2);
        Map<String, String> map3 = this.i;
        id.a();
        String strM = gu.m();
        ik ikVarB = im.b();
        String strE = ikVarB != null ? ikVarB.e() : null;
        boolean z2 = false;
        if ((strM == null || id.a(strM).w.cwe) && (strE == null || ikVarB.b()) && (!(ikVarB != null && ikVarB.d()) || id.a(strE).w.cwe)) {
            if (gu.a()) {
                zA = hc.a(gu.c(), "android.permission.ACCESS_WIFI_STATE");
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean zA2 = hc.a(gu.c(), "android.permission.ACCESS_FINE_LOCATION");
                    if (zA && zA2) {
                        zA = true;
                    } else {
                        zA = false;
                    }
                }
            } else {
                zA = false;
            }
            if (zA) {
                id.a();
                int i = id.e().w.wf;
                ihVarA = ii.a(ii.a(i), ii.a(i, 1));
            } else {
                ihVarA = null;
            }
        } else {
            ihVarA = null;
        }
        HashMap map4 = new HashMap();
        if (ihVarA != null) {
            map4.put("c-ap-bssid", String.valueOf(ihVarA.a));
        }
        map3.putAll(map4);
        Map<String, String> map5 = this.i;
        id.a();
        ArrayList arrayList = id.h() ? (ArrayList) ij.b() : null;
        HashMap map6 = new HashMap();
        if (arrayList != null && arrayList.size() > 0) {
            map6.put("v-ap-bssid", String.valueOf(((ih) arrayList.get(arrayList.size() - 1)).a));
        }
        map5.putAll(map6);
        this.i.putAll(ig.a(this.y.a()));
        this.i.putAll(ig.a());
        this.i.putAll(ig.b());
        this.i.put("skdv", c().ver);
        this.i.put("skdm", this.e.a(c().m, c().e));
        if (this.c != null) {
            this.i.put("p-keywords", this.c);
        }
        String str2 = "M10N_CONTEXT_ACTIVITY";
        if (this.y.m() != null && "others".equals(this.y.m())) {
            str2 = "M10N_CONTEXT_OTHER";
        }
        this.i.put("m10n_context", str2);
        if (this.y.c() != null) {
            for (Map.Entry<String, String> entry : this.y.c().entrySet()) {
                if (!this.i.containsKey(entry.getKey())) {
                    this.i.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (this.d != null) {
            this.i.putAll(this.d);
        }
        if (this.y.i() != Long.MIN_VALUE) {
            this.i.put("im-plid", String.valueOf(this.y.i()));
        }
        if (this.y.h() != Long.MIN_VALUE) {
            this.i.put("as-plid", String.valueOf(this.y.h()));
        }
        this.i.put("int-origin", this.y.b());
        JSONObject jSONObject = ((fo) fb.a("signals", this.v, null)).ext;
        if (jSONObject != null && jSONObject.length() > 0) {
            this.i.put("im-ext", jSONObject.toString());
        }
        Map<String, String> map7 = this.i;
        ASRequestParams aSRequestParams = this.f;
        map7.put("has-dynamic-mediation", String.valueOf(aSRequestParams != null && aSRequestParams.d));
        if (this.y.h() != Long.MIN_VALUE) {
            ik ikVarB2 = im.b();
            String strG = ikVarB2 != null ? ikVarB2.g() : null;
            if (strG != null) {
                this.i.put("as-ext", strG);
            }
        }
        ASRequestParams aSRequestParams2 = this.f;
        if (aSRequestParams2 != null) {
            if (aSRequestParams2.b != null) {
                this.i.put("a9_params", this.f.b);
            }
            if (this.f.a != null) {
                this.i.put("publisher_keys", this.f.a);
            }
            if (this.f.c != null) {
                this.i.put("vc_user_id", this.f.c);
            }
        }
        Map<String, String> map8 = A;
        if (map8 != null) {
            a(map8);
        }
        if (Build.VERSION.SDK_INT >= 29 && (strD = hj.d()) != null) {
            this.i.put("d-device-gesture-margins", strD);
        }
        Map<String, String> map9 = this.i;
        ez ezVar = (ez) fb.a("ads", this.v, null);
        if ((ezVar != null && ezVar.cctEnabled) && g.a(gu.c()) != null) {
            z2 = true;
        }
        map9.put("cct-enabled", String.valueOf(z2));
        this.i.putAll(hn.c());
    }
}
