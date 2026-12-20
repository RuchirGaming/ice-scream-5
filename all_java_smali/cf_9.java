package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class cf<T> extends asq<hg, aa<T>> {
    private final String a;
    private final Context b;
    private final hg c;
    private final at d;
    private final cj<T> e;

    protected static boolean a(int i) {
        return 204 == i;
    }

    public cf(Context context, hg hgVar, String str, String str2, cj<T> cjVar, asp.a<aa<T>> aVar, kd<hg, aa<T>> kdVar) {
        super(context, hgVar.f().f(), str, aVar, hgVar, kdVar);
        a((arq) new arh(hgVar.h(), 0, 1.0f));
        this.a = str2;
        this.c = hgVar;
        this.b = context.getApplicationContext();
        this.e = cjVar;
        this.d = new at();
    }

    @Override // com.yandex.mobile.ads.impl.arm
    public final Map<String, String> a() throws ars {
        HashMap map = new HashMap();
        String strA = fc.a(this.b);
        if (strA != null) {
            map.put(are.YMAD_SESSION_DATA.a(), strA);
        }
        map.put(are.YMAD_RENDER_AD_IDS.a(), this.d.a(this.b));
        map.put(are.YMAD_IMPRESSION_AD_IDS.a(), this.d.b(this.b));
        return map;
    }

    @Override // com.yandex.mobile.ads.impl.asq
    protected final aro<aa<T>> a(arl arlVar, int i) {
        if (b(arlVar, i)) {
            Map<String, String> map = arlVar.c;
            com.yandex.mobile.ads.b bVarA = com.yandex.mobile.ads.b.a(cb.a(map, are.YMAD_TYPE));
            if (bVarA == this.c.a()) {
                aa<T> aaVarA = this.e.a(this.b, this.c).a(arlVar, map, bVarA);
                if (!a(i)) {
                    return aro.a(aaVarA, asd.a(arlVar));
                }
            }
        }
        return aro.a(r.a(arlVar));
    }

    protected boolean b(arl arlVar, int i) {
        return 200 == i && a(arlVar);
    }

    protected static boolean a(arl arlVar) {
        return arlVar.b != null && arlVar.b.length > 0;
    }

    @Override // com.yandex.mobile.ads.impl.asq, com.yandex.mobile.ads.impl.arm
    protected final arz a(arz arzVar) {
        return super.a((arz) r.a(arzVar.a));
    }

    @Override // com.yandex.mobile.ads.impl.arm
    public final String b() {
        String strB = super.b();
        return d() == 0 ? Uri.parse(strB).buildUpon().encodedQuery(this.a).build().toString() : strB;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    public final byte[] c() throws ars {
        byte[] bArrC = super.c();
        if (1 != d()) {
            return bArrC;
        }
        try {
            return this.a != null ? this.a.getBytes(C.UTF8_NAME) : bArrC;
        } catch (UnsupportedEncodingException unused) {
            return bArrC;
        }
    }
}
