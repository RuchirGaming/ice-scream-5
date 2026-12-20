package com.applovin.impl.mediation.debugger.a.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.internal.view.SupportMenu;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b implements AppLovinCommunicatorSubscriber, Comparable<b> {
    private final k a;
    private final a b;
    private int c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final String j;
    private final String k;
    private final String l;
    private String m;
    private final String n;
    private final String o;
    private final int p;
    private final List<MaxAdFormat> q;
    private final List<d> r;
    private final List<com.applovin.impl.mediation.debugger.a.b.a> s;
    private final List<String> t;
    private final c u;

    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");

        private final String e;

        a(String str) {
            this.e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a() {
            return this.e;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.a.b.b$b, reason: collision with other inner class name */
    public enum EnumC0025b {
        NOT_SUPPORTED("Not Supported", SupportMenu.CATEGORY_MASK, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", SupportMenu.CATEGORY_MASK, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", SupportMenu.CATEGORY_MASK, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");

        private final String f;
        private final int g;
        private final String h;

        EnumC0025b(String str, int i2, String str2) {
            this.f = str;
            this.g = i2;
            this.h = str2;
        }

        public String a() {
            return this.f;
        }

        public int b() {
            return this.g;
        }

        public String c() {
            return this.h;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x010e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0120  */
    /* JADX WARN: Code duplicated, block: B:34:0x012b  */
    public b(JSONObject jSONObject, k kVar) {
        String adapterVersion;
        String sdkVersion;
        boolean zIsBeta;
        int iLastIndexOf;
        String lowerCase;
        this.a = kVar;
        this.j = JsonUtils.getString(jSONObject, "name", "");
        this.k = JsonUtils.getString(jSONObject, "display_name", "");
        this.l = JsonUtils.getString(jSONObject, "adapter_class", "");
        this.o = JsonUtils.getString(jSONObject, "latest_adapter_version", "");
        this.t = a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "configuration", new JSONObject());
        this.r = a(jSONObject2, kVar);
        this.s = b(jSONObject2, kVar);
        this.u = new c(jSONObject2, kVar);
        this.h = JsonUtils.getBoolean(JsonUtils.getJSONObject(jSONObject, "test_mode", new JSONObject()), "supported", true).booleanValue();
        this.i = JsonUtils.getBoolean(jSONObject, "test_mode_requires_init", false).booleanValue();
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        this.d = list != null ? Utils.checkClassesExistence(list) : Utils.checkClassExistence(JsonUtils.getString(jSONObject, "existence_class", ""));
        List<MaxAdFormat> listEmptyList = Collections.emptyList();
        MaxAdapter maxAdapterA = com.applovin.impl.mediation.c.c.a(this.l, kVar);
        if (maxAdapterA != null) {
            this.e = true;
            try {
                adapterVersion = maxAdapterA.getAdapterVersion();
                try {
                    sdkVersion = maxAdapterA.getSdkVersion() != null ? maxAdapterA.getSdkVersion() : "";
                    try {
                        listEmptyList = a(maxAdapterA);
                        zIsBeta = maxAdapterA.isBeta();
                    } catch (Throwable th) {
                        th = th;
                        r.i("MediatedNetwork", "Failed to load adapter for network " + this.j + ". Please check that you have a compatible network SDK integrated. Error: " + th);
                        zIsBeta = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sdkVersion = "";
                }
            } catch (Throwable th3) {
                th = th3;
                adapterVersion = "";
                sdkVersion = adapterVersion;
            }
            this.n = adapterVersion;
            this.m = sdkVersion;
            this.q = listEmptyList;
            this.g = Utils.checkClassExistence(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", (JSONObject) null), "adapter_class", ""));
            this.b = u();
            this.f = adapterVersion.equals(this.o) && !zIsBeta;
            Context contextJ = kVar.J();
            iLastIndexOf = this.j.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                lowerCase = this.j.toLowerCase().substring(0, iLastIndexOf);
            } else {
                lowerCase = this.j.toLowerCase();
            }
            this.p = contextJ.getResources().getIdentifier("applovin_ic_mediation_" + lowerCase, "drawable", contextJ.getPackageName());
            this.c = MaxAdapter.InitializationStatus.WAITING_FOR_INIT.getCode();
            AppLovinCommunicator.getInstance(contextJ).subscribe(this, "adapter_initialization_status");
        }
        this.e = false;
        adapterVersion = "";
        sdkVersion = adapterVersion;
        zIsBeta = false;
        this.n = adapterVersion;
        this.m = sdkVersion;
        this.q = listEmptyList;
        this.g = Utils.checkClassExistence(JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "alternative_network", (JSONObject) null), "adapter_class", ""));
        this.b = u();
        this.f = adapterVersion.equals(this.o) && !zIsBeta;
        Context contextJ2 = kVar.J();
        iLastIndexOf = this.j.lastIndexOf("_");
        if (iLastIndexOf != -1) {
            lowerCase = this.j.toLowerCase().substring(0, iLastIndexOf);
        } else {
            lowerCase = this.j.toLowerCase();
        }
        this.p = contextJ2.getResources().getIdentifier("applovin_ic_mediation_" + lowerCase, "drawable", contextJ2.getPackageName());
        this.c = MaxAdapter.InitializationStatus.WAITING_FOR_INIT.getCode();
        AppLovinCommunicator.getInstance(contextJ2).subscribe(this, "adapter_initialization_status");
    }

    private List<MaxAdFormat> a(MaxAdapter maxAdapter) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxRewardedInterstitialAdapter) {
            arrayList.add(MaxAdFormat.REWARDED_INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            arrayList.add(MaxAdFormat.MREC);
        }
        return arrayList;
    }

    private List<String> a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    private List<d> a(JSONObject jSONObject, k kVar) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                arrayList.add(new d(next, jSONObject2.getString(next), kVar.J()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.a.b.a> b(JSONObject jSONObject, k kVar) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "dependencies", new JSONArray());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new com.applovin.impl.mediation.debugger.a.b.a(jSONObject2, kVar));
            }
        }
        return arrayList;
    }

    private a u() {
        if (!this.d && !this.e) {
            return a.MISSING;
        }
        Iterator<d> it = this.r.iterator();
        while (it.hasNext()) {
            if (!it.next().c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        Iterator<com.applovin.impl.mediation.debugger.a.b.a> it2 = this.s.iterator();
        while (it2.hasNext()) {
            if (!it2.next().c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        if (this.u.a() && !this.u.b()) {
            return a.INVALID_INTEGRATION;
        }
        if (this.d) {
            if (this.e) {
                return a.COMPLETE;
            }
            if (this.g) {
                return a.MISSING;
            }
        }
        return a.INCOMPLETE_INTEGRATION;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        return this.k.compareToIgnoreCase(bVar.k);
    }

    public a a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public EnumC0025b c() {
        if (!this.h) {
            return EnumC0025b.NOT_SUPPORTED;
        }
        if (this.b == a.INVALID_INTEGRATION) {
            return EnumC0025b.INVALID_INTEGRATION;
        }
        if (this.a.H().a()) {
            return (this.i && (this.c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) ? EnumC0025b.NOT_INITIALIZED : EnumC0025b.READY;
        }
        return EnumC0025b.DISABLED;
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String g() {
        return this.j;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    public String h() {
        return this.k;
    }

    public String i() {
        return this.m;
    }

    public String j() {
        return this.n;
    }

    public String k() {
        return this.o;
    }

    public String l() {
        return this.l;
    }

    public List<String> m() {
        return this.t;
    }

    public int n() {
        return this.p;
    }

    public List<MaxAdFormat> o() {
        return this.q;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.l.equals(string)) {
            this.c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter maxAdapterA = com.applovin.impl.mediation.c.c.a(string, this.a);
            if (maxAdapterA == null || this.m.equals(maxAdapterA.getSdkVersion())) {
                return;
            }
            this.m = maxAdapterA.getSdkVersion();
            this.a.af().a(this.m, string);
        }
    }

    public List<d> p() {
        return this.r;
    }

    public List<com.applovin.impl.mediation.debugger.a.b.a> q() {
        return this.s;
    }

    public final c r() {
        return this.u;
    }

    public final k s() {
        return this.a;
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n---------- ");
        sb.append(this.j);
        sb.append(" ----------");
        sb.append("\nStatus  - ");
        sb.append(this.b.a());
        sb.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb.append((!this.d || TextUtils.isEmpty(this.m)) ? "UNAVAILABLE" : this.m);
        sb.append("\nAdapter - ");
        if (this.e && !TextUtils.isEmpty(this.n)) {
            str = this.n;
        }
        sb.append(str);
        if (this.u.a() && !this.u.b()) {
            sb.append("\n* ");
            sb.append(this.u.c());
        }
        for (d dVar : p()) {
            if (!dVar.c()) {
                sb.append("\n* MISSING ");
                sb.append(dVar.a());
                sb.append(": ");
                sb.append(dVar.b());
            }
        }
        for (com.applovin.impl.mediation.debugger.a.b.a aVar : q()) {
            if (!aVar.c()) {
                sb.append("\n* MISSING ");
                sb.append(aVar.a());
                sb.append(": ");
                sb.append(aVar.b());
            }
        }
        return sb.toString();
    }

    public String toString() {
        return "MediatedNetwork{name=" + this.j + ", displayName=" + this.k + ", sdkAvailable=" + this.d + ", sdkVersion=" + this.m + ", adapterAvailable=" + this.e + ", adapterVersion=" + this.n + "}";
    }
}
