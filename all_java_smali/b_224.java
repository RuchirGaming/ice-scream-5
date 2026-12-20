package com.applovin.impl.mediation.debugger.ui.c;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.e;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends d {
    private final com.applovin.impl.mediation.debugger.a.b.b a;
    private List<c> b;
    private final List<c> d;
    private final List<c> e;
    private final List<c> f;
    private final List<c> g;
    private SpannedString h;

    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    b(com.applovin.impl.mediation.debugger.a.b.b bVar, Context context) {
        super(context);
        this.a = bVar;
        if (bVar.a() == com.applovin.impl.mediation.debugger.a.b.b.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.h = new SpannedString(spannableString);
        } else {
            this.h = new SpannedString("");
        }
        this.b = d();
        this.d = a(bVar.p());
        this.e = a(bVar.r());
        this.f = b(bVar.q());
        this.g = h();
        notifyDataSetChanged();
    }

    private int a(boolean z) {
        return z ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
    }

    private c a(com.applovin.impl.mediation.debugger.a.b.b.EnumC0025b enumC0025b) {
        c.a aVarP = c.p();
        if (enumC0025b == com.applovin.impl.mediation.debugger.a.b.b.EnumC0025b.READY) {
            aVarP.a(this.c);
        }
        return aVarP.a("Test Mode").b(enumC0025b.a()).b(enumC0025b.b()).d(enumC0025b.c()).a(true).a();
    }

    private List<c> a(com.applovin.impl.mediation.debugger.a.b.c cVar) {
        ArrayList arrayList = new ArrayList(1);
        if (cVar.a()) {
            boolean zB = cVar.b();
            arrayList.add(c.a(zB ? c.b.RIGHT_DETAIL : c.b.DETAIL).a("Cleartext Traffic").b(zB ? null : this.h).d(cVar.c()).a(a(zB)).c(b(zB)).a(true ^ zB).a());
        }
        return arrayList;
    }

    private List<c> a(List<com.applovin.impl.mediation.debugger.a.b.d> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (com.applovin.impl.mediation.debugger.a.b.d dVar : list) {
                boolean zC = dVar.c();
                arrayList.add(c.a(zC ? c.b.RIGHT_DETAIL : c.b.DETAIL).a(dVar.a()).b(zC ? null : this.h).d(dVar.b()).a(a(zC)).c(b(zC)).a(!zC).a());
            }
        }
        return arrayList;
    }

    private int b(boolean z) {
        return e.a(z ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.c);
    }

    private List<c> b(List<com.applovin.impl.mediation.debugger.a.b.a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            for (com.applovin.impl.mediation.debugger.a.b.a aVar : list) {
                boolean zC = aVar.c();
                arrayList.add(c.a(zC ? c.b.RIGHT_DETAIL : c.b.DETAIL).a(aVar.a()).b(zC ? null : this.h).d(aVar.b()).a(a(zC)).c(b(zC)).a(!zC).a());
            }
        }
        return arrayList;
    }

    private c c(List<String> list) {
        return c.p().a("Region/VPN Required").b(CollectionUtils.implode(list, ", ", list.size())).a();
    }

    private List<c> d() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(e());
        arrayList.add(f());
        arrayList.add(g());
        return arrayList;
    }

    private c e() {
        c.a aVarB = c.p().a("SDK").b(this.a.i());
        if (TextUtils.isEmpty(this.a.i())) {
            aVarB.a(a(this.a.d())).c(b(this.a.d()));
        }
        return aVarB.a();
    }

    private String e(int i) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() == i || MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() == i || MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() == i) {
            return "Initialized";
        }
        if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i) {
            return "Failure";
        }
        return MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i ? "Initializing..." : "Waiting to Initialize...";
    }

    private c f() {
        c.a aVarB = c.p().a("Adapter").b(this.a.j());
        if (TextUtils.isEmpty(this.a.j())) {
            aVarB.a(a(this.a.e())).c(b(this.a.e()));
        }
        return aVarB.a();
    }

    private c g() {
        c.a aVarB;
        boolean z = false;
        if (this.a.s().B().b()) {
            aVarB = c.p().a("Initialize with Activity Context").d("Please ensure that you are initializing the AppLovin MAX SDK with an Activity Context.").a(a(false)).c(b(false));
            z = true;
        } else {
            aVarB = c.p().a("Initialization Status").b(e(this.a.b()));
        }
        return aVarB.a(z).a();
    }

    private List<c> h() {
        ArrayList arrayList = new ArrayList(2);
        if (this.a.c() != com.applovin.impl.mediation.debugger.a.b.b.EnumC0025b.NOT_SUPPORTED) {
            if (this.a.m() != null) {
                arrayList.add(c(this.a.m()));
            }
            arrayList.add(a(this.a.c()));
        }
        return arrayList;
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected int a(int i) {
        List<c> list;
        if (i == a.INTEGRATIONS.ordinal()) {
            list = this.b;
        } else if (i == a.PERMISSIONS.ordinal()) {
            list = this.d;
        } else if (i == a.CONFIGURATION.ordinal()) {
            list = this.e;
        } else {
            list = i == a.DEPENDENCIES.ordinal() ? this.f : this.g;
        }
        return list.size();
    }

    public com.applovin.impl.mediation.debugger.a.b.b a() {
        return this.a;
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected c b(int i) {
        if (i == a.INTEGRATIONS.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("INTEGRATIONS");
        }
        if (i == a.PERMISSIONS.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("PERMISSIONS");
        }
        if (i == a.CONFIGURATION.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("CONFIGURATION");
        }
        return i == a.DEPENDENCIES.ordinal() ? new com.applovin.impl.mediation.debugger.ui.d.e("DEPENDENCIES") : new com.applovin.impl.mediation.debugger.ui.d.e("TEST ADS");
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.d
    protected List<c> c(int i) {
        if (i == a.INTEGRATIONS.ordinal()) {
            return this.b;
        }
        if (i == a.PERMISSIONS.ordinal()) {
            return this.d;
        }
        if (i == a.CONFIGURATION.ordinal()) {
            return this.e;
        }
        return i == a.DEPENDENCIES.ordinal() ? this.f : this.g;
    }

    public void c() {
        this.b = d();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }
}
