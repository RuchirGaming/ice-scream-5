package com.yandex.mobile.ads.nativeads;

import android.view.View;
import com.yandex.mobile.ads.impl.ahm;
import com.yandex.mobile.ads.impl.ahn;
import com.yandex.mobile.ads.impl.aht;
import com.yandex.mobile.ads.impl.ahu;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.hg;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class am<T extends View> {
    private final g a;
    private final j b;
    private final ar c;
    private final Map<String, ahm> d;
    private final an e;

    public am(T t, aq<T> aqVar, hg hgVar, j jVar, com.yandex.mobile.ads.impl.az azVar, g gVar, u uVar, ahn ahnVar) {
        this.a = gVar;
        this.b = jVar;
        ahu ahuVar = new ahu(ahnVar, hgVar, azVar, uVar.d());
        ar arVarA = aqVar.a(t);
        this.c = arVarA;
        this.d = new aht(arVarA, this.b, ahuVar).a();
        this.e = new an();
    }

    final void a() {
        for (ahm ahmVar : this.d.values()) {
            if (ahmVar != null) {
                ahmVar.a();
            }
        }
    }

    public final View c() {
        return this.c.a();
    }

    public final ar d() {
        return this.c;
    }

    public final ahm a(akx akxVar) {
        if (akxVar != null) {
            return this.d.get(akxVar.a());
        }
        return null;
    }

    public final g e() {
        return this.a;
    }

    public final j f() {
        return this.b;
    }

    public final NativeAdViewBinder b() {
        View viewA = this.c.a();
        if (viewA != null) {
            return an.a(viewA, this.c);
        }
        return null;
    }
}
