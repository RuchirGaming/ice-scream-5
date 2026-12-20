package com.applovin.impl.mediation.debugger.ui.b;

import android.content.Context;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.sdk.h;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.e;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends d implements AppLovinCommunicatorSubscriber {
    private k a;
    private List<com.applovin.impl.mediation.debugger.a.a.a> b;
    private String d;
    private String e;
    private String f;
    private final StringBuilder g;
    private final AtomicBoolean h;
    private boolean i;
    private List<com.applovin.impl.mediation.debugger.a.b.b> j;
    private List<com.applovin.impl.mediation.debugger.a.b.b> k;
    private List<com.applovin.impl.mediation.debugger.a.b.b> l;
    private List<com.applovin.impl.mediation.debugger.a.b.b> m;
    private List<c> n;
    private List<c> o;
    private List<c> p;
    private List<c> q;
    private List<c> r;
    private List<c> s;
    private List<c> t;

    public enum a {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        COUNT
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.b.b$b, reason: collision with other inner class name */
    public enum EnumC0030b {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        INCOMPLETE_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    public b(Context context) {
        super(context);
        this.g = new StringBuilder("");
        this.h = new AtomicBoolean();
        this.i = false;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
    }

    private c a(String str, String str2) {
        c.a aVarA = c.p().a(str);
        if (StringUtils.isValidString(str2)) {
            aVarA.b(str2);
        } else {
            aVarA.a(R.drawable.applovin_ic_x_mark);
            aVarA.c(e.a(R.color.applovin_sdk_xmarkColor, this.c));
        }
        return aVarA.a();
    }

    private void a(c.a aVar, String str) {
        aVar.c("MAX Ad Review").d(str).a(R.drawable.applovin_ic_x_mark).c(e.a(R.color.applovin_sdk_xmarkColor, this.c)).a(true);
    }

    private void a(StringBuilder sb, String str) {
        String string = sb.toString();
        if (string.length() + str.length() >= ((Integer) this.a.a(com.applovin.impl.sdk.c.b.aj)).intValue()) {
            r.f("MediationDebuggerListAdapter", string);
            this.g.append(string);
            sb.setLength(1);
        }
        sb.append(str);
    }

    private void a(List<com.applovin.impl.mediation.debugger.a.b.b> list) {
        List<com.applovin.impl.mediation.debugger.a.b.b> list2;
        for (com.applovin.impl.mediation.debugger.a.b.b bVar : list) {
            if (bVar.a() == com.applovin.impl.mediation.debugger.a.b.b.a.INCOMPLETE_INTEGRATION || bVar.a() == com.applovin.impl.mediation.debugger.a.b.b.a.INVALID_INTEGRATION) {
                list2 = this.j;
                list2.add(bVar);
            } else {
                if (bVar.a() == com.applovin.impl.mediation.debugger.a.b.b.a.COMPLETE) {
                    this.k.add(bVar);
                    list2 = this.m;
                } else if (bVar.a() == com.applovin.impl.mediation.debugger.a.b.b.a.MISSING) {
                    list2 = this.l;
                }
                list2.add(bVar);
            }
        }
    }

    private List<c> b(List<com.applovin.impl.mediation.debugger.a.b.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<com.applovin.impl.mediation.debugger.a.b.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.applovin.impl.mediation.debugger.ui.b.a.a(it.next(), this.c));
        }
        return arrayList;
    }

    private void j() {
        Map<String, String> metaData;
        StringBuilder sb = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb.append("\n========== APP INFO ==========");
        sb.append("\nDev Build - " + Utils.isPubInDebugMode(this.c));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nTest Mode - ");
        sb2.append(this.a.H().a() ? "enabled" : "disabled");
        sb.append(sb2.toString());
        sb.append("\nTarget SDK - " + this.a.T().g().get("target_sdk"));
        sb.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.a.a(com.applovin.impl.sdk.c.b.dy);
        String safedkVersion = Utils.getSafedkVersion();
        sb.append("\nSDK Version - " + str);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("\nPlugin Version - ");
        if (!StringUtils.isValidString(str2)) {
            str2 = "None";
        }
        sb3.append(str2);
        sb.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\nAd Review Version - ");
        if (!StringUtils.isValidString(safedkVersion)) {
            safedkVersion = "Disabled";
        }
        sb4.append(safedkVersion);
        sb.append(sb4.toString());
        if (this.a.g() && (metaData = Utils.getMetaData(this.a.p())) != null) {
            String str3 = metaData.get("UnityVersion");
            StringBuilder sb5 = new StringBuilder();
            sb5.append("\nUnity Version - ");
            sb5.append(StringUtils.isValidString(str3) ? str3 : "None");
            sb.append(sb5.toString());
        }
        sb.append("\n========== PRIVACY ==========");
        sb.append(h.a(this.c));
        sb.append("\n========== NETWORKS ==========");
        Iterator<com.applovin.impl.mediation.debugger.a.b.b> it = this.k.iterator();
        while (it.hasNext()) {
            a(sb, it.next().t());
        }
        Iterator<com.applovin.impl.mediation.debugger.a.b.b> it2 = this.j.iterator();
        while (it2.hasNext()) {
            a(sb, it2.next().t());
        }
        sb.append("\n========== AD UNITS ==========");
        Iterator<com.applovin.impl.mediation.debugger.a.a.a> it3 = this.b.iterator();
        while (it3.hasNext()) {
            a(sb, it3.next().f());
        }
        sb.append("\n========== END ==========");
        r.f("MediationDebuggerListAdapter", sb.toString());
        this.g.append(sb.toString());
    }

    private List<c> k() {
        String str;
        ArrayList arrayList = new ArrayList(5);
        try {
            str = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        arrayList.add(c.p().a("Package Name").b(this.c.getPackageName()).a());
        c.a aVarA = c.p().a("App Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(aVarA.b(str).a());
        arrayList.add(c.p().a("OS").b(Utils.getAndroidOSInfo()).a());
        arrayList.add(c.p().a("Account").b(StringUtils.isValidString(this.f) ? this.f : "None").a());
        arrayList.add(c.p().a("Mediation Provider").b(StringUtils.isValidString(this.a.s()) ? this.a.s() : "None").a());
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    private List<c> l() {
        String string;
        Map<String, String> metaData;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c.p().a("SDK Version").b(AppLovinSdk.VERSION).a());
        String str = (String) this.a.a(com.applovin.impl.sdk.c.b.dy);
        c.a aVarA = c.p().a("Plugin Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(aVarA.b(str).a());
        c.a aVarA2 = c.p().a("Ad Review Version");
        String safedkVersion = Utils.getSafedkVersion();
        if (StringUtils.isValidString(safedkVersion)) {
            String safedkSdkKey = Utils.getSafedkSdkKey();
            if (!StringUtils.isValidString(safedkSdkKey) || safedkSdkKey.equals(this.a.x())) {
                aVarA2.b(safedkVersion);
            } else {
                StringBuilder sb = new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your ");
                sb.append(this.a.g() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated");
                sb.append(" from the correct account.");
                string = sb.toString();
            }
            arrayList.add(aVarA2.a());
            if (this.a.g() && (metaData = Utils.getMetaData(this.a.p())) != null) {
                String str2 = metaData.get("UnityVersion");
                arrayList.add(a("Unity Version", StringUtils.isValidString(str2) ? str2 : "None"));
            }
            return arrayList;
        }
        string = "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.";
        a(aVarA2, string);
        arrayList.add(aVarA2.a());
        if (this.a.g()) {
            String str3 = metaData.get("UnityVersion");
            arrayList.add(a("Unity Version", StringUtils.isValidString(str3) ? str3 : "None"));
        }
        return arrayList;
    }

    private List<c> m() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new com.applovin.impl.mediation.debugger.ui.b.a.b(h.a(), true, this.c));
        arrayList.add(new com.applovin.impl.mediation.debugger.ui.b.a.b(h.b(), false, this.c));
        arrayList.add(new com.applovin.impl.mediation.debugger.ui.b.a.b(h.c(), true, this.c));
        return arrayList;
    }

    private List<c> n() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(c.p().a("View Ad Units (" + this.b.size() + ")").a(this.c).a(true).a());
        arrayList.add(o());
        return arrayList;
    }

    private c o() {
        c.a aVarP = c.p();
        if (!this.a.H().a()) {
            aVarP.a(this.c);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.H().c() != null ? "" : "Select ");
        sb.append("Live Network");
        return aVarP.a(sb.toString()).b(this.a.H().a() ? "Enable" : null).b(-16776961).d("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").a(true).a();
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected int a(int i) {
        List<c> list;
        if (i == EnumC0030b.APP_INFO.ordinal()) {
            list = this.n;
        } else if (i == EnumC0030b.MAX.ordinal()) {
            list = this.o;
        } else if (i == EnumC0030b.PRIVACY.ordinal()) {
            list = this.p;
        } else if (i == EnumC0030b.ADS.ordinal()) {
            list = this.q;
        } else if (i == EnumC0030b.INCOMPLETE_NETWORKS.ordinal()) {
            list = this.r;
        } else {
            list = i == EnumC0030b.COMPLETED_NETWORKS.ordinal() ? this.s : this.t;
        }
        return list.size();
    }

    public void a(List<com.applovin.impl.mediation.debugger.a.b.b> list, List<com.applovin.impl.mediation.debugger.a.a.a> list2, String str, String str2, String str3, k kVar) {
        this.a = kVar;
        this.b = list2;
        this.d = str;
        this.e = str2;
        this.f = str3;
        if (list != null && this.h.compareAndSet(false, true)) {
            kVar.z().b("MediationDebuggerListAdapter", "Populating networks...");
            a(list);
            this.n.addAll(k());
            this.o.addAll(l());
            this.p.addAll(m());
            this.q.addAll(n());
            this.r = b(this.j);
            this.s = b(this.k);
            this.t = b(this.l);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            AppLovinCommunicator.getInstance(this.c).subscribe(this, arrayList);
            j();
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.debugger.ui.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.notifyDataSetChanged();
            }
        });
    }

    public void a(boolean z) {
        this.i = z;
    }

    public boolean a() {
        return this.h.get();
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected int b() {
        return EnumC0030b.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected c b(int i) {
        if (i == EnumC0030b.APP_INFO.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("APP INFO");
        }
        if (i == EnumC0030b.MAX.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("MAX");
        }
        if (i == EnumC0030b.PRIVACY.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("PRIVACY");
        }
        if (i == EnumC0030b.ADS.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("ADS");
        }
        if (i == EnumC0030b.INCOMPLETE_NETWORKS.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("INCOMPLETE INTEGRATIONS");
        }
        return i == EnumC0030b.COMPLETED_NETWORKS.ordinal() ? new com.applovin.impl.mediation.debugger.ui.d.e("COMPLETED INTEGRATIONS") : new com.applovin.impl.mediation.debugger.ui.d.e("MISSING INTEGRATIONS");
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected List<c> c(int i) {
        if (i == EnumC0030b.APP_INFO.ordinal()) {
            return this.n;
        }
        if (i == EnumC0030b.MAX.ordinal()) {
            return this.o;
        }
        if (i == EnumC0030b.PRIVACY.ordinal()) {
            return this.p;
        }
        if (i == EnumC0030b.ADS.ordinal()) {
            return this.q;
        }
        if (i == EnumC0030b.INCOMPLETE_NETWORKS.ordinal()) {
            return this.r;
        }
        return i == EnumC0030b.COMPLETED_NETWORKS.ordinal() ? this.s : this.t;
    }

    public boolean c() {
        return this.i;
    }

    public k d() {
        return this.a;
    }

    public List<com.applovin.impl.mediation.debugger.a.a.a> e() {
        return this.b;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.e;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public List<com.applovin.impl.mediation.debugger.a.b.b> h() {
        return this.m;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.p = m();
        } else {
            if (!"network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
                return;
            }
            this.r = b(this.j);
            this.s = b(this.k);
        }
        i();
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.h.get() + "}";
    }
}
