package com.yandex.metrica.impl.ob;

import com.ironsource.environment.TokenConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.js, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1596js {
    public final String a;
    public final String b;

    @Deprecated
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;

    public C1596js(Lx.a aVar) {
        this.a = aVar.d("dId");
        this.b = aVar.d("uId");
        this.c = aVar.c("kitVer");
        this.d = aVar.d("analyticsSdkVersionName");
        this.e = aVar.d("kitBuildNumber");
        this.f = aVar.d("kitBuildType");
        this.g = aVar.d("appVer");
        this.h = aVar.optString("app_debuggable", "0");
        this.i = aVar.d("appBuild");
        this.j = aVar.d("osVer");
        this.l = aVar.d("lang");
        this.m = aVar.d(TokenConstants.MINIMIZED_IS_ROOT_DEVICE);
        this.p = aVar.d("commit_hash");
        this.n = aVar.optString("app_framework", _c.b());
        int iOptInt = aVar.optInt("osApiLev", -1);
        this.k = iOptInt == -1 ? null : String.valueOf(iOptInt);
        int iOptInt2 = aVar.optInt("attribution_id", 0);
        this.o = iOptInt2 > 0 ? String.valueOf(iOptInt2) : null;
    }

    public C1596js() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }
}
