package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ci<T> {
    private final Context a;
    private final hg b;
    private final co c = new co();
    private final cp d = new cp();
    private final cr e = new cr();
    private final cn f = new cn();
    private final ck<T> g;

    public ci(Context context, hg hgVar, ck<T> ckVar) {
        this.a = context.getApplicationContext();
        this.b = hgVar;
        this.g = ckVar;
    }

    public final aa<T> a(arl arlVar, Map<String, String> map, com.yandex.mobile.ads.b bVar) {
        aa.a aVar = new aa.a();
        aVar.c(this.b.d());
        aVar.a(bVar);
        int iC = cb.c(map, are.YMAD_HEADER_WIDTH);
        int iC2 = cb.c(map, are.YMAD_HEADER_HEIGHT);
        aVar.a(iC);
        aVar.b(iC2);
        String strA = cb.a(map, are.YMAD_TYPE_FORMAT);
        String strA2 = cb.a(map, are.YMAD_PRODUCT_TYPE);
        aVar.a(strA);
        aVar.b(strA2);
        ar arVarB = this.b.b();
        ev evVar = null;
        aVar.a(arVarB != null ? arVarB.c() : null);
        aVar.a(cb.e(map, are.YMAD_SHOW_NOTICE));
        aVar.d(cb.a(map, are.YMAD_NOTICE_DELAY, new cb.a<Long>() { // from class: com.yandex.mobile.ads.impl.ci.1
            @Override // com.yandex.mobile.ads.impl.cb.a
            public final /* synthetic */ Long a(String str) {
                return fc.a(str, (Long) 0L);
            }
        }));
        aVar.e(cb.a(map, are.YMAD_VISIBILITY_PERCENT, new cb.a<Integer>() { // from class: com.yandex.mobile.ads.impl.ci.2
            @Override // com.yandex.mobile.ads.impl.cb.a
            public final /* synthetic */ Integer a(String str) {
                return Integer.valueOf(Math.min(fc.b(str), aa.a.intValue()));
            }
        }));
        aVar.b(cb.e(map, are.YMAD_CLICK_TRACKING_URLS));
        aVar.c(cb.e(map, are.YMAD_RENDER_TRACKING_URLS));
        aVar.f(cb.c(map, are.YMAD_PREFETCH_COUNT));
        aVar.c(cb.c(map, are.YMAD_REFRESH_PERIOD));
        aVar.d(cb.c(map, are.YMAD_RELOAD_TIMEOUT));
        aVar.e(cb.c(map, are.YMAD_EMPTY_INTERVAL));
        aVar.g(cb.a(map, are.YMAD_SERVER_LOG_ID));
        aVar.d(cb.a(map, are.YMAD_RENDERER));
        aVar.a(cn.a(map));
        Map<String, String> map2 = arlVar.c;
        Integer numC = fc.c(cb.a(map2, are.YMAD_REWARD_AMOUNT));
        String strA3 = cb.a(map2, are.YMAD_REWARD_TYPE);
        String strA4 = strA3 != null ? cl.a(strA3.getBytes()) : null;
        bx bxVar = (numC == null || TextUtils.isEmpty(strA4)) ? null : new bx(numC.intValue(), strA4);
        String strD = cb.d(map2, are.YMAD_REWARD_URL);
        aVar.a(new by.a().a(bxVar).a(!TextUtils.isEmpty(strD) ? new bz(strD) : null).a(cb.b(map2, are.YMAD_SERVER_SIDE_REWARD)).a());
        Map<String, String> map3 = arlVar.c;
        String strD2 = cb.d(map3, are.YMAD_FALSE_CLICK_URL);
        Long lA = fc.a(cb.a(map3, are.YMAD_FALSE_CLICK_INTERVAL), (Long) null);
        if (strD2 != null && lA != null) {
            evVar = new ev(strD2, lA.longValue());
        }
        aVar.a(evVar);
        String strA5 = cb.a(map, are.YMAD_SESSION_DATA);
        are.YMAD_SESSION_DATA.a();
        fc.a(this.a, strA5);
        aVar.a(cb.b(map, are.YMAD_ROTATION_ENABLED));
        aVar.b(cb.b(map, are.YMAD_NON_SKIPPABLE_AD_ENABLED));
        boolean zB = cb.b(map, are.YMAD_MEDIATION);
        aVar.d(zB);
        if (zB) {
            aVar.a(cp.a(arlVar));
        } else {
            aVar.a(this.g.a(arlVar));
        }
        aVar.e(cb.a(map, are.YMAD_SOURCE));
        aVar.f(cb.a(map, are.YMAD_ID));
        aVar.c(cb.b(map, are.YMAD_ADAPTER_IMPRESSION_ENABLED));
        return aVar.a();
    }
}
