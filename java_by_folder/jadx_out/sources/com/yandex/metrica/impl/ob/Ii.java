package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ii {
    private final Ji a;
    private final Li b;
    private final Ti.a c;

    public Ii(Ji ji, Li li) {
        this(ji, li, new Ti.a());
    }

    public Ti a() {
        HashMap map = new HashMap();
        map.put("preferences", _i.c.a);
        return this.c.a("client storage", this.a.a(), this.a.b(), new SparseArray<>(), new Vi("metrica.db", map));
    }

    public Ti b() {
        return this.c.a(Constants.ParametersKeys.MAIN, this.a.c(), this.a.d(), this.a.h(), new Vi(Constants.ParametersKeys.MAIN, this.b.a()));
    }

    public Ti c() {
        HashMap map = new HashMap();
        map.put("preferences", _i.c.a);
        map.put("binary_data", _i.b.a);
        map.put("startup", _i.c.a);
        map.put("l_dat", _i.a.a);
        map.put("lbs_dat", _i.a.a);
        return this.c.a("metrica.db", this.a.e(), this.a.f(), this.a.g(), new Vi("metrica.db", map));
    }

    public Ii(Ji ji, Li li, Ti.a aVar) {
        this.a = ji;
        this.b = li;
        this.c = aVar;
    }
}
