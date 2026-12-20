package com.yandex.metrica.impl.ob;

import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1795rg extends AbstractC1744pg {
    private final C1657lz b;

    public C1795rg(Qe qe) {
        this(qe, new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        if (!qeA.r().c() || !qeA.E()) {
            return false;
        }
        Jj jjI = qeA.i();
        HashSet<C1483fm> hashSetC = c();
        try {
            ArrayList<C1483fm> arrayListB = b();
            if (Dx.a(hashSetC, arrayListB)) {
                qeA.B();
                return false;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<C1483fm> it = arrayListB.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            qeA.u().c(W.a(w, new JSONObject().put("features", jSONArray).toString()));
            jjI.f(jSONArray.toString());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    ArrayList<C1483fm> b() {
        try {
            Qe qeA = a();
            PackageInfo packageInfoB = this.b.b(qeA.j(), qeA.j().getPackageName(), 16384);
            ArrayList<C1483fm> arrayList = new ArrayList<>();
            AbstractC1456em abstractC1456emA = AbstractC1456em.a.a();
            if (packageInfoB != null && packageInfoB.reqFeatures != null) {
                for (FeatureInfo featureInfo : packageInfoB.reqFeatures) {
                    arrayList.add(abstractC1456emA.a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    HashSet<C1483fm> c() {
        String strD = a().i().d();
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        try {
            HashSet<C1483fm> hashSet = new HashSet<>();
            JSONArray jSONArray = new JSONArray(strD);
            for (int i = 0; i < jSONArray.length(); i++) {
                hashSet.add(new C1483fm(jSONArray.getJSONObject(i)));
            }
            return hashSet;
        } catch (Throwable unused) {
            return null;
        }
    }

    public C1795rg(Qe qe, C1657lz c1657lz) {
        super(qe);
        this.b = c1657lz;
    }
}
