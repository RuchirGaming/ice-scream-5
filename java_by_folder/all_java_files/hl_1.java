package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hl {
    public final n A;
    public final g B;
    final g C;
    final n D;
    final Context a;
    final SharedPreferences b;
    final n c;
    final n d;
    final j e;
    final j f;
    final n g;
    final j h;
    final k i;
    final k j;
    final k k;
    final n l;
    final j m;
    final i n;
    final k o;
    final i p;
    final n q;
    final n r;
    final j s;
    final j t;
    final n u;
    final n v;
    final n w;
    final n x;
    final n y;
    final n z;

    public static hl a(Context context) {
        return new hl(context);
    }

    private hl(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("fiverocks", 0);
        this.b = sharedPreferences;
        this.c = new n(sharedPreferences, TapjoyConstants.TJC_SDK_PLACEMENT);
        this.d = new n(this.b, "ir");
        this.e = new j(this.b, "fql", 0);
        this.f = new j(this.b, "fq", 0);
        this.g = new n(this.b, "push");
        this.h = new j(this.b, "ss", 0);
        this.i = new k(this.b, "std");
        this.j = new k(this.b, "slt");
        this.k = new k(this.b, "sld");
        this.l = new n(this.b, "ptc");
        this.m = new j(this.b, "pc", 0);
        this.n = new i(this.b, "ptp");
        this.o = new k(this.b, "lpt");
        this.p = new i(this.b, "plp");
        this.q = new n(this.b, "adv");
        this.r = new n(this.b, "ui");
        this.s = new j(this.b, "ul", -1);
        this.t = new j(this.b, "uf", -1);
        this.u = new n(this.b, TapjoyConstants.TJC_USER_VARIABLE_1);
        this.v = new n(this.b, TapjoyConstants.TJC_USER_VARIABLE_2);
        this.w = new n(this.b, TapjoyConstants.TJC_USER_VARIABLE_3);
        this.x = new n(this.b, TapjoyConstants.TJC_USER_VARIABLE_4);
        this.y = new n(this.b, TapjoyConstants.TJC_USER_VARIABLE_5);
        this.z = new n(this.b, "utags");
        this.A = new n(this.b, "idfa");
        this.B = new g(this.b, "idfa.optout");
        this.C = new g(this.b, "push.optout");
        this.D = new n(this.b, "appId");
    }

    final SharedPreferences.Editor a() {
        return this.b.edit();
    }

    public final String b() {
        String string = this.b.getString("ir", null);
        if (string != null) {
            if (string.length() > 0) {
                return string;
            }
            return null;
        }
        File file = new File(hb.c(this.a), TapjoyConstants.TJC_REFERRER);
        if (file.exists()) {
            try {
                string = bb.a(file, af.c);
            } catch (IOException unused) {
            }
        }
        this.b.edit().putString("ir", string != null ? string : "").apply();
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final void a(boolean z) {
        m.a(this.b, "gcm.onServer", z);
    }
}
