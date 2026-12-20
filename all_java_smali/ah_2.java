package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.constants.Events;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.ReportDBAdapter;
import com.yandex.mobile.ads.AdRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ah {
    private final String A;
    private final String B;
    private final String C;
    private final String D;
    private final String E;
    private final Map<String, String> F;
    private final Long G;
    private final String H;
    private final String I;
    private final String J;
    private final String K;
    private final String L;
    private final String M;
    private final String N;
    private final String O;
    private final String P;
    private final String Q;
    private final String R;
    private final String S;
    private final String T;
    private final String U;
    private final Integer V;
    private final String W;
    private final String X;
    private final Boolean Y;
    private final String Z;
    private final String a;
    private final String aa;
    private final String ab;
    private StringBuilder ac;
    private final String b;
    private final String c;
    private final String d;
    private final Integer e;
    private final Integer f;
    private final String g;
    private final String h;
    private final Integer i;
    private final Integer j;
    private final Float k;
    private final Location l;
    private final Integer m;
    private final Integer n;
    private final String o;
    private final String p;
    private final AdRequest q;
    private final Integer r;
    private final Integer s;
    private final String t;
    private final Boolean u;
    private final String v;
    private final Boolean w;
    private final String x;
    private final Integer y;
    private final String z;

    /* synthetic */ ah(a aVar, byte b) {
        this(aVar);
    }

    private ah(a<?> aVar) {
        this.c = ((a) aVar).i;
        this.b = ((a) aVar).h;
        this.a = ((a) aVar).g;
        this.d = ((a) aVar).j;
        this.e = ((a) aVar).k;
        this.f = ((a) aVar).l;
        this.g = ((a) aVar).m;
        this.h = ((a) aVar).n;
        this.i = ((a) aVar).p;
        this.j = ((a) aVar).q;
        this.k = ((a) aVar).r;
        this.l = ((a) aVar).o;
        this.m = ((a) aVar).s;
        this.n = ((a) aVar).t;
        this.o = ((a) aVar).u;
        this.p = ((a) aVar).v;
        this.q = ((a) aVar).w;
        this.r = ((a) aVar).x;
        this.s = ((a) aVar).y;
        this.t = ((a) aVar).z;
        this.u = ((a) aVar).A;
        this.v = ((a) aVar).B;
        this.w = ((a) aVar).C;
        this.x = ((a) aVar).D;
        this.y = ((a) aVar).E;
        this.z = ((a) aVar).F;
        this.A = ((a) aVar).G;
        this.B = ((a) aVar).H;
        this.C = ((a) aVar).I;
        this.D = ((a) aVar).J;
        this.E = ((a) aVar).K;
        this.F = ((a) aVar).e;
        this.G = ((a) aVar).L;
        this.H = ((a) aVar).M;
        this.I = ((a) aVar).N;
        this.J = ((a) aVar).O;
        this.K = ((a) aVar).P;
        this.L = ((a) aVar).Q;
        this.M = ((a) aVar).R;
        this.N = ((a) aVar).S;
        this.O = ((a) aVar).T;
        this.P = ((a) aVar).U;
        this.Q = ((a) aVar).V;
        this.R = ((a) aVar).W;
        this.S = ((a) aVar).X;
        this.T = ((a) aVar).Y;
        this.U = ((a) aVar).Z;
        this.V = Integer.valueOf(((a) aVar).aa);
        this.W = ((a) aVar).ab;
        this.X = ((a) aVar).ac;
        this.Y = ((a) aVar).f;
        this.ab = ((a) aVar).af;
        this.Z = ((a) aVar).ad;
        this.aa = ((a) aVar).ae;
    }

    public static final class a<T> {
        private Boolean A;
        private String B;
        private Boolean C;
        private String D;
        private Integer E;
        private String F;
        private String G;
        private String H;
        private String I;
        private String J;
        private String K;
        private Long L;
        private String M;
        private String N;
        private String O;
        private String P;
        private String Q;
        private String R;
        private String S;
        private String T;
        private String U;
        private String V;
        private String W;
        private String X;
        private String Y;
        private String Z;
        private final hu a;
        private int aa;
        private String ab;
        private String ac;
        private String ad;
        private String ae;
        private String af;
        private final ac b;
        private final fr c;
        private final boolean d;
        private final Map<String, String> e;
        private Boolean f;
        private String g;
        private String h;
        private String i;
        private String j;
        private Integer k;
        private Integer l;
        private String m;
        private String n;
        private Location o;
        private Integer p;
        private Integer q;
        private Float r;
        private Integer s;
        private Integer t;
        private String u;
        private String v;
        private AdRequest w;
        private Integer x;
        private Integer y;
        private String z;

        /* synthetic */ a(boolean z, byte b) {
            this(z);
        }

        private a(boolean z) {
            this.e = new HashMap();
            this.d = z;
            this.a = new hu();
            this.b = new ac();
            this.c = new fr();
        }

        final a<T> a(String str) {
            this.i = str;
            return this;
        }

        final a<T> b(String str) {
            this.h = str;
            return this;
        }

        final a<T> c(String str) {
            this.g = str;
            return this;
        }

        final a<T> d(String str) {
            this.N = str;
            return this;
        }

        final a<T> a(com.yandex.mobile.ads.b bVar) {
            if (bVar != null) {
                this.j = bVar.a();
            }
            return this;
        }

        final a<T> a(Context context, ar arVar) {
            if (arVar != null) {
                this.m = arVar.c().a();
                this.k = Integer.valueOf(arVar.b(context));
                this.l = Integer.valueOf(arVar.a(context));
            }
            return this;
        }

        final a<T> a(Context context) {
            this.o = this.d ? null : jk.a(context).a();
            return this;
        }

        final a<T> b(Context context) {
            this.p = Integer.valueOf(fo.c(context));
            this.q = Integer.valueOf(fo.d(context));
            this.r = Float.valueOf(fo.e(context));
            this.aa = fo.f(context);
            return this;
        }

        final a<T> c(Context context) {
            if (1 == context.getResources().getConfiguration().orientation) {
                this.n = "portrait";
            } else {
                this.n = "landscape";
            }
            return this;
        }

        final a<T> a(Integer num) {
            this.E = num;
            return this;
        }

        final a<T> a(AdRequest adRequest) {
            String strDecode;
            if (adRequest != null) {
                String strDecode2 = null;
                this.w = this.d ? null : adRequest;
                String contextQuery = adRequest.getContextQuery();
                if (TextUtils.isEmpty(contextQuery)) {
                    strDecode = null;
                } else {
                    String strEncode = Uri.encode(contextQuery);
                    if (strEncode != null && strEncode.length() > 1024) {
                        kq.b("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. First %s bytes of the parameter will be used", 1024, 1024);
                        String strEncode2 = Uri.encode(" ");
                        String strSubstring = strEncode.substring(0, 1024);
                        strEncode = strEncode.startsWith(strEncode2, 1024) ? strSubstring : strSubstring.substring(0, strSubstring.lastIndexOf(strEncode2));
                    }
                    strDecode = Uri.decode(strEncode);
                }
                this.F = strDecode;
                List<String> contextTags = adRequest.getContextTags();
                StringBuilder sb = new StringBuilder();
                if (contextTags != null) {
                    String str = "";
                    for (String str2 : contextTags) {
                        if (!TextUtils.isEmpty(str2)) {
                            sb.append(str);
                            sb.append(str2);
                            sb.append("\n");
                            str = ExifInterface.GPS_MEASUREMENT_3D;
                        }
                    }
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string)) {
                    String strEncode3 = Uri.encode(string);
                    if (strEncode3 != null && strEncode3.length() > 2048) {
                        kq.b("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. First %s bytes of the parameter will be used", 2048, 2048);
                        String strEncode4 = Uri.encode("\n");
                        strEncode3 = strEncode3.substring(0, 2048);
                        if (!strEncode3.endsWith(strEncode4)) {
                            strEncode3 = strEncode3.substring(0, strEncode3.lastIndexOf(strEncode4));
                        }
                    }
                    strDecode2 = Uri.decode(strEncode3);
                }
                this.G = strDecode2;
                this.ab = cv.a(adRequest.getAge());
                this.ac = cv.a(adRequest.getGender());
                a(cv.a(adRequest.getParameters()));
            }
            return this;
        }

        final a<T> a(String[] strArr) {
            this.H = c(strArr);
            return this;
        }

        final a<T> b(String[] strArr) {
            this.I = c(strArr);
            return this;
        }

        private static String c(String[] strArr) {
            if (strArr == null || strArr.length <= 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            String str = "";
            for (String str2 : strArr) {
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str);
                    sb.append(str2);
                    str = ",";
                }
            }
            return sb.toString();
        }

        final a<T> a(ak akVar) {
            if (akVar != null) {
                this.J = akVar.a();
            }
            return this;
        }

        final a<T> a(al alVar) {
            if (alVar != null && al.PROMO == alVar) {
                this.K = alVar.a();
            }
            return this;
        }

        public final a<T> a(Map<String, String> map) {
            if (map != null) {
                this.e.putAll(map);
            }
            return this;
        }

        final a<T> d(Context context) {
            this.s = fk.a(context);
            this.t = fk.b(context);
            this.u = fk.d(context);
            this.v = fk.c(context);
            return this;
        }

        final a<T> e(Context context) {
            this.x = fk.e(context);
            this.y = fk.f(context);
            this.z = fk.g(context);
            return this;
        }

        final a<T> a(Context context, String str) {
            this.Q = this.a.a(context);
            this.R = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
            this.S = Build.VERSION.RELEASE;
            this.T = Build.MANUFACTURER;
            this.U = Build.MODEL;
            this.V = hw.a(context);
            if (this.d) {
                str = null;
            }
            this.Z = str;
            return this;
        }

        final a<T> a() {
            this.af = ac.a();
            return this;
        }

        final a<T> b() {
            this.ad = fr.a();
            this.ae = fr.b();
            return this;
        }

        final a<T> e(String str) {
            this.O = str;
            return this;
        }

        final a<T> f(String str) {
            this.P = str;
            return this;
        }

        final a<T> c() {
            this.f = hs.a().e();
            return this;
        }

        final a<T> a(im imVar) {
            if (imVar != null) {
                Boolean boolValueOf = Boolean.valueOf(imVar.b());
                this.A = boolValueOf;
                if (!this.d && !boolValueOf.booleanValue()) {
                    this.B = imVar.a();
                }
            }
            return this;
        }

        final a<T> b(im imVar) {
            if (imVar != null) {
                Boolean boolValueOf = Boolean.valueOf(imVar.b());
                this.C = boolValueOf;
                if (!this.d && !boolValueOf.booleanValue()) {
                    this.D = imVar.a();
                }
            }
            return this;
        }

        final a<T> a(long j) {
            this.L = Long.valueOf(j);
            return this;
        }

        final a<T> g(String str) {
            this.M = str;
            return this;
        }

        public final String d() {
            return new ah(this, (byte) 0).toString();
        }

        final a<T> f(Context context) {
            this.W = context.getPackageName();
            this.X = fd.a(context);
            this.Y = fd.b(context);
            return this;
        }
    }

    public static a<?> a(boolean z) {
        return new a<>(z, (byte) 0);
    }

    public final String toString() {
        if (!TextUtils.isEmpty(this.ac)) {
            return this.ac.toString();
        }
        this.ac = new StringBuilder();
        a("ad_unit_id", this.c);
        a("uuid", this.b);
        a("mauid", this.a);
        a("width", this.e);
        a("height", this.f);
        a("ad_size_type", this.g);
        a("orientation", this.h);
        a("screen_width", this.i);
        a("screen_height", this.j);
        a("scalefactor", this.k);
        a("mcc", this.m);
        a("mnc", this.n);
        a("ad_type", this.d);
        a("network_type", this.o);
        a("carrier", this.p);
        a("cellid", this.r);
        a("lac", this.s);
        a("wifi", this.t);
        a("dnt", this.u);
        a("google_aid", this.v);
        a("huawei_dnt", this.w);
        a("huawei_oaid", this.x);
        a("battery_charge", this.y);
        a("context_query", this.z);
        a("context_taglist", this.A);
        a("image_sizes", this.B);
        a("app_supported_features", this.C);
        a("response_ad_format", this.D);
        a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.E);
        a("debug_yandexuid", this.I);
        a(ReportDBAdapter.ReportColumns.COLUMN_USER_ID, this.J);
        a("session_random", this.G);
        a(Events.CHARSET, this.H);
        a(TapjoyConstants.TJC_DEVICE_TYPE_NAME, this.L);
        a("os_name", this.M);
        a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, this.N);
        a("manufacturer", this.O);
        a("model", this.P);
        a("locale", this.Q);
        a("app_id", this.R);
        a("app_version_code", this.S);
        a("app_version_name", this.T);
        a("appmetrica_version", this.ab);
        a("device-id", this.U);
        a("screen_dpi", this.V);
        a("age", this.W);
        a(InneractiveMediationDefs.KEY_GENDER, this.X);
        a("user_consent", this.Y);
        a("autograb", this.K);
        a("sdk_version", this.Z);
        a("sdk_version_name", this.aa);
        a(this.F);
        AdRequest adRequest = this.q;
        if (adRequest != null) {
            a(adRequest.getLocation());
        }
        AdRequest adRequest2 = this.q;
        if (adRequest2 == null || adRequest2.getLocation() == null) {
            a(this.l);
        }
        return this.ac.toString();
    }

    private void a(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a(entry.getKey(), entry.getValue());
            }
        }
    }

    private void a(String str, Object obj) {
        if (obj != null) {
            a();
            StringBuilder sb = this.ac;
            sb.append(Uri.encode(str));
            sb.append(Constants.RequestParameters.EQUAL);
            sb.append(Uri.encode(obj.toString()));
        }
    }

    private void a(String str, Boolean bool) {
        if (bool != null) {
            a(str, Integer.valueOf(bool.booleanValue() ? 1 : 0));
        }
    }

    private void a(Location location) {
        if (location != null) {
            a("lat", String.valueOf(location.getLatitude()));
            a("lon", String.valueOf(location.getLongitude()));
            a("location_timestamp", String.valueOf(location.getTime()));
            a("precision", String.valueOf((int) location.getAccuracy()));
        }
    }

    private void a() {
        StringBuilder sb = this.ac;
        sb.append(TextUtils.isEmpty(sb) ? "" : Constants.RequestParameters.AMPERSAND);
    }

    public static String a(hg hgVar) {
        String strD = hgVar.f().d();
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strD);
        sb.append(strD.endsWith("/") ? "" : "/");
        sb.append("v4/ad");
        return sb.toString();
    }

    public static a a(Context context, hg hgVar) {
        boolean zA = hi.a(context);
        hr hrVarF = hgVar.f();
        hq hqVarE = hgVar.e();
        return a(zA).a(hgVar.c()).a(hgVar.a()).a(hqVarE.a()).b(hqVarE.b()).f(context).a().a(fk.h(context)).a(hgVar.d()).g(C.UTF8_NAME).d(hrVarF.e()).a(context, hrVarF.a()).a(hgVar.j()).e(context).a(context).c(context).d(context).a(hgVar.k()).b(context).b().a(fc.a).a(context, hgVar.b()).a(hgVar.l()).b(hgVar.n()).e(hgVar.o()).f(hgVar.q()).b(hrVarF.b()).c(hrVarF.c());
    }
}
