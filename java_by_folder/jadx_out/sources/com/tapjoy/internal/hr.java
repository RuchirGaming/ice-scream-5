package com.tapjoy.internal;

import com.applovin.sdk.AppLovinEventParameters;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.purchasing.core.TransactionDetailsUtilities;
import com.vungle.warren.model.ReportDBAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hr {
    public static String a(fb fbVar) {
        bc bcVarB = new bc().c().a(TapjoyConstants.TJC_SDK_PLACEMENT).b(fbVar.t).a("os_name").b(fbVar.k).a("os_ver").b(fbVar.l).a("device_id").b(fbVar.h).a("device_maker").b(fbVar.i).a("device_model").b(fbVar.j).a(TapjoyConstants.TJC_PACKAGE_ID).b(fbVar.r).a(TapjoyConstants.TJC_PACKAGE_SIGN).b(fbVar.s).a("locale").b(fbVar.p).a(TapjoyConstants.TJC_DEVICE_TIMEZONE).b(fbVar.q);
        if (fbVar.m != null) {
            bcVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY).a((Number) fbVar.m);
        }
        if (fbVar.n != null) {
            bcVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH).a((Number) fbVar.n);
        }
        if (fbVar.o != null) {
            bcVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT).a((Number) fbVar.o);
        }
        if (fbVar.g != null) {
            bcVarB.a("mac").b(fbVar.g);
        }
        if (fbVar.u != null) {
            bcVarB.a(TapjoyConstants.TJC_DEVICE_COUNTRY_SIM).b(fbVar.u);
        }
        if (fbVar.v != null) {
            bcVarB.a("country_net").b(fbVar.v);
        }
        if (fbVar.w != null) {
            bcVarB.a("imei").b(fbVar.w);
        }
        if (fbVar.x != null) {
            bcVarB.a(TapjoyConstants.TJC_ANDROID_ID).b(fbVar.x);
        }
        return bcVarB.d().toString();
    }

    public static String a(ev evVar) {
        bc bcVarC = new bc().c();
        if (evVar.e != null) {
            bcVarC.a(TapjoyConstants.TJC_PACKAGE_VERSION).b(evVar.e);
        }
        if (evVar.f != null) {
            bcVarC.a(TapjoyConstants.TJC_PACKAGE_REVISION).a((Number) evVar.f);
        }
        if (evVar.g != null) {
            bcVarC.a("data_ver").b(evVar.g);
        }
        if (evVar.h != null) {
            bcVarC.a(TapjoyConstants.TJC_INSTALLER).b(evVar.h);
        }
        if (evVar.i != null) {
            bcVarC.a("store").b(evVar.i);
        }
        return bcVarC.d().toString();
    }

    public static String a(fi fiVar) {
        return a(fiVar, null);
    }

    private static String a(fi fiVar, ew ewVar) {
        String strB;
        bc bcVarC = new bc().c();
        if (fiVar.s != null) {
            bcVarC.a(TapjoyConstants.TJC_INSTALLED).a((Number) fiVar.s);
        }
        if (fiVar.t != null) {
            bcVarC.a(TapjoyConstants.TJC_REFERRER).b(fiVar.t);
        }
        if (fiVar.G != null) {
            bcVarC.a("idfa").b(fiVar.G);
            if (fiVar.H != null && fiVar.H.booleanValue()) {
                bcVarC.a("idfa_optout").a(1L);
            }
        } else if (ewVar != null && ewVar.r != null && he.a.equals(ewVar.r) && (strB = hp.b()) != null) {
            bcVarC.a("idfa").b(strB);
            if (hp.c()) {
                bcVarC.a("idfa_optout").a(1L);
            }
        }
        if (fiVar.u != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY).a(Math.max(fiVar.u.intValue(), 1));
        }
        if (fiVar.v != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY).a(Math.max(fiVar.v.intValue(), 1));
        }
        if (fiVar.w.size() > 0) {
            ArrayList arrayList = new ArrayList(fiVar.w.size());
            for (ff ffVar : fiVar.w) {
                if (ffVar.h != null) {
                    arrayList.add(ffVar.f);
                }
            }
            if (!arrayList.isEmpty()) {
                bcVarC.a("push").a();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bcVarC.b((String) it.next());
                }
                bcVarC.b();
            }
        }
        bcVarC.a("session").c();
        if (fiVar.x != null) {
            bcVarC.a("total_count").a((Number) fiVar.x);
        }
        if (fiVar.y != null) {
            bcVarC.a("total_length").a((Number) fiVar.y);
        }
        if (fiVar.z != null) {
            bcVarC.a("last_at").a((Number) fiVar.z);
        }
        if (fiVar.A != null) {
            bcVarC.a("last_length").a((Number) fiVar.A);
        }
        bcVarC.d();
        bcVarC.a("purchase").c();
        if (fiVar.B != null) {
            bcVarC.a("currency").b(fiVar.B);
        }
        if (fiVar.C != null) {
            bcVarC.a("total_count").a((Number) fiVar.C);
        }
        if (fiVar.D != null) {
            bcVarC.a("total_price").a((Number) fiVar.D);
        }
        if (fiVar.E != null) {
            bcVarC.a("last_at").a((Number) fiVar.E);
        }
        if (fiVar.F != null) {
            bcVarC.a("last_price").a((Number) fiVar.F);
        }
        bcVarC.d();
        if (fiVar.I != null) {
            bcVarC.a(ReportDBAdapter.ReportColumns.COLUMN_USER_ID).b(fiVar.I);
        }
        if (fiVar.J != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_LEVEL).a((Number) fiVar.J);
        }
        if (fiVar.K != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_FRIEND_COUNT).a((Number) fiVar.K);
        }
        if (fiVar.L != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_VARIABLE_1).b(fiVar.L);
        }
        if (fiVar.M != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_VARIABLE_2).b(fiVar.M);
        }
        if (fiVar.N != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_VARIABLE_3).b(fiVar.N);
        }
        if (fiVar.O != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_VARIABLE_4).b(fiVar.O);
        }
        if (fiVar.P != null) {
            bcVarC.a(TapjoyConstants.TJC_USER_VARIABLE_5).b(fiVar.P);
        }
        if (fiVar.Q.size() > 0) {
            bcVarC.a("tags").a((Collection) fiVar.Q);
        }
        if (Boolean.TRUE.equals(fiVar.R)) {
            bcVarC.a("push_optout").a(1L);
        }
        return bcVarC.d().toString();
    }

    private static String a(ew ewVar, boolean z, boolean z2, boolean z3) {
        bc bcVarB = new bc().c().a("type").b(a(ewVar.n)).a("name").b(ewVar.o);
        bcVarB.a("time");
        if (ewVar.q != null) {
            bcVarB.a((Number) ewVar.p);
            bcVarB.a("systime").a((Number) ewVar.q);
        } else if (u.c() && ewVar.r != null && ewVar.s != null && he.a.equals(ewVar.r)) {
            bcVarB.a(u.a(ewVar.s.longValue()));
            bcVarB.a("systime").a((Number) ewVar.p);
        } else {
            bcVarB.a((Number) ewVar.p);
        }
        if (ewVar.t != null) {
            bcVarB.a(IronSourceConstants.EVENTS_DURATION).a((Number) ewVar.t);
        }
        if (!z && ewVar.u != null) {
            bcVarB.a(TJAdUnitConstants.String.VIDEO_INFO).a((bg) new bh(a(ewVar.u)));
        }
        if (!z2 && ewVar.v != null) {
            bcVarB.a(TapjoyConstants.TJC_APP_PLACEMENT).a((bg) new bh(a(ewVar.v)));
        }
        if (!z3 && ewVar.w != null) {
            bcVarB.a("user").a((bg) new bh(a(ewVar.w, ewVar)));
        }
        if (ewVar.y != null) {
            bcVarB.a("event_seq").a((Number) ewVar.y);
        }
        if (ewVar.z != null) {
            bc bcVarA = bcVarB.a("event_prev");
            ey eyVar = ewVar.z;
            bc bcVarB2 = new bc().c().a("type").b(a(eyVar.e)).a("name").b(eyVar.f);
            if (eyVar.g != null) {
                bcVarB2.a(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY).b(eyVar.g);
            }
            bcVarA.a((bg) new bh(bcVarB2.d().toString()));
        }
        if (ewVar.A != null) {
            bc bcVarA2 = bcVarB.a("purchase");
            fe feVar = ewVar.A;
            bc bcVarB3 = new bc().c().a("product_id").b(feVar.h);
            if (feVar.i != null) {
                bcVarB3.a("product_quantity").a((Number) feVar.i);
            }
            if (feVar.j != null) {
                bcVarB3.a("product_price").a((Number) feVar.j);
            }
            if (feVar.k != null) {
                bcVarB3.a("product_price_currency").b(feVar.k);
            }
            if (feVar.s != null) {
                bcVarB3.a("currency_price").b(feVar.s);
            }
            if (feVar.l != null) {
                bcVarB3.a("product_type").b(feVar.l);
            }
            if (feVar.m != null) {
                bcVarB3.a("product_title").b(feVar.m);
            }
            if (feVar.n != null) {
                bcVarB3.a("product_description").b(feVar.n);
            }
            if (feVar.o != null) {
                bcVarB3.a(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER).b(feVar.o);
            }
            if (feVar.p != null) {
                bcVarB3.a("transaction_state").a((Number) feVar.p);
            }
            if (feVar.q != null) {
                bcVarB3.a("transaction_date").a((Number) feVar.q);
            }
            if (feVar.r != null) {
                bcVarB3.a("campaign_id").b(feVar.r);
            }
            if (feVar.t != null) {
                bcVarB3.a(TransactionDetailsUtilities.RECEIPT).b(feVar.t);
            }
            if (feVar.u != null) {
                bcVarB3.a(InAppPurchaseMetaData.KEY_SIGNATURE).b(feVar.u);
            }
            bcVarA2.a((bg) new bh(bcVarB3.d().toString()));
        }
        if (ewVar.B != null) {
            bcVarB.a("exception").b(ewVar.B);
        }
        try {
            if (ewVar.D != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (ewVar.C != null) {
                    bi.b(ewVar.C).a(linkedHashMap);
                }
                fd fdVar = ewVar.D;
                if (fdVar.d != null) {
                    linkedHashMap.put("fq7_change", fdVar.d);
                }
                if (fdVar.e != null) {
                    linkedHashMap.put("fq30_change", fdVar.e);
                }
                if (fdVar.f != null) {
                    linkedHashMap.put(TJAdUnitConstants.PARAM_PUSH_ID, fdVar.f);
                }
                bcVarB.a("meta").a((Map) linkedHashMap);
            } else if (ewVar.C != null) {
                bcVarB.a("meta").a((bg) new bh(ewVar.C));
            }
        } catch (IOException unused) {
        }
        if (ewVar.I != null) {
            bcVarB.a(TJAdUnitConstants.String.USAGE_TRACKER_DIMENSIONS).a((bg) new bh(ewVar.I));
        }
        if (ewVar.J != null) {
            bcVarB.a("count").a((Number) ewVar.J);
        }
        if (ewVar.K != null) {
            bcVarB.a("first_time").a((Number) ewVar.K);
        }
        if (ewVar.L != null) {
            bcVarB.a("last_time").a((Number) ewVar.L);
        }
        if (ewVar.E != null) {
            bcVarB.a(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY).b(ewVar.E);
        }
        if (ewVar.F != null) {
            bcVarB.a("p1").b(ewVar.F);
        }
        if (ewVar.G != null) {
            bcVarB.a("p2").b(ewVar.G);
        }
        if (ewVar.H.size() > 0) {
            bcVarB.a(TJAdUnitConstants.String.USAGE_TRACKER_VALUES).c();
            for (fa faVar : ewVar.H) {
                bcVarB.a(faVar.e).a((Number) faVar.f);
            }
            bcVarB.d();
        }
        return bcVarB.d().toString();
    }

    public static String a(ex exVar) {
        boolean z;
        boolean z2;
        bc bcVarA = new bc().a();
        fb fbVar = null;
        ev evVar = null;
        fi fiVar = null;
        for (ew ewVar : exVar.d) {
            boolean z3 = true;
            if (fbVar == null || !fbVar.equals(ewVar.u)) {
                fbVar = ewVar.u;
                z = false;
            } else {
                z = true;
            }
            if (evVar == null || !evVar.equals(ewVar.v)) {
                evVar = ewVar.v;
                z2 = false;
            } else {
                z2 = true;
            }
            if (fiVar == null || !fiVar.equals(ewVar.w)) {
                fiVar = ewVar.w;
                z3 = false;
            }
            bcVarA.a((bg) new bh(a(ewVar, z, z2, z3)));
        }
        return bcVarA.b().toString();
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.hr$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ez.values().length];
            a = iArr;
            try {
                iArr[ez.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ez.CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ez.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ez.USAGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static String a(ez ezVar) {
        int i = AnonymousClass1.a[ezVar.ordinal()];
        if (i == 1) {
            return TapjoyConstants.TJC_APP_PLACEMENT;
        }
        if (i == 2) {
            return "campaign";
        }
        if (i == 3) {
            return "custom";
        }
        if (i == 4) {
            return "usages";
        }
        throw new RuntimeException();
    }
}
