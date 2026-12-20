package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1959xo {
    private Context a;

    public C1959xo(Context context) {
        this.a = context;
    }

    private void b(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all.size() > 0) {
            for (String str : a(all, Go.h.b())) {
                String string = sharedPreferences.getString(new Io(Go.h.b(), str).a(), null);
                Go go = new Go(this.a, str);
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(go.h(null))) {
                    go.j(string).a();
                }
            }
        }
    }

    private void c(Ni ni, SharedPreferences sharedPreferences) {
        Iterator<String> it = a(sharedPreferences.getAll(), Go.h.b()).iterator();
        while (it.hasNext()) {
            a(ni, it.next());
        }
    }

    public void a() {
        SharedPreferences sharedPreferencesA = Jo.a(this.a, "_bidoptpreferences");
        if (sharedPreferencesA.getAll().size() > 0) {
            a(sharedPreferencesA);
            b(sharedPreferencesA);
            sharedPreferencesA.edit().clear().apply();
        }
    }

    private List<String> a(Map<String, ?> map, String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : map.keySet()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2.replace(str, ""));
            }
        }
        return arrayList;
    }

    public void b() {
        Ni niJ = C1616kl.a(this.a).j();
        SharedPreferences sharedPreferencesA = Jo.a(this.a, "_startupserviceinfopreferences");
        a(niJ, sharedPreferencesA);
        b(niJ, sharedPreferencesA);
        a(niJ, this.a.getPackageName());
        c(niJ, sharedPreferencesA);
    }

    private void a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(Go.g.b(), null);
        Go go = new Go(this.a);
        if (TextUtils.isEmpty(string) || !TextUtils.isEmpty(go.b(null))) {
            return;
        }
        go.i(string).a();
        sharedPreferences.edit().remove(Go.g.b()).apply();
    }

    private void a(Ni ni, String str) {
        Nj nj = new Nj(ni, str);
        Go go = new Go(this.a, str);
        String strH = go.h(null);
        if (!TextUtils.isEmpty(strH)) {
            nj.n(strH);
        }
        String strF = go.f();
        if (!TextUtils.isEmpty(strF)) {
            nj.h(strF);
        }
        String strC = go.c(null);
        if (!TextUtils.isEmpty(strC)) {
            nj.i(strC);
        }
        String strD = go.d(null);
        if (!TextUtils.isEmpty(strD)) {
            nj.j(strD);
        }
        String strF2 = go.f(null);
        if (!TextUtils.isEmpty(strF2)) {
            nj.l(strF2);
        }
        String strE = go.e(null);
        if (!TextUtils.isEmpty(strE)) {
            nj.k(strE);
        }
        long jA = go.a(-1L);
        if (jA != -1) {
            nj.a(jA);
        }
        String strG = go.g(null);
        if (!TextUtils.isEmpty(strG)) {
            nj.m(strG);
        }
        nj.a();
        go.e();
    }

    private void b(Ni ni, SharedPreferences sharedPreferences) {
        Nj nj = new Nj(ni, this.a.getPackageName());
        boolean z = sharedPreferences.getBoolean(Go.p.b(), false);
        if (z) {
            nj.a(z).a();
        }
    }

    private void a(Ni ni, SharedPreferences sharedPreferences) {
        Nj nj = new Nj(ni, null);
        String string = sharedPreferences.getString(Go.g.b(), null);
        if (TextUtils.isEmpty(string) || !TextUtils.isEmpty(nj.c().b)) {
            return;
        }
        nj.g(string).a();
        sharedPreferences.edit().remove(Go.g.b()).apply();
    }
}
