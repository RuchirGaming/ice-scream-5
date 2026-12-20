package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.aky;
import com.yandex.mobile.ads.impl.ala;
import com.yandex.mobile.ads.impl.alc;
import com.yandex.mobile.ads.impl.ald;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.alh;
import com.yandex.mobile.ads.impl.apj;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ab {
    private final ale a;
    private final j b;
    private final i c;
    private final bl d;
    private final Set<NativeAdImageLoadingListener> f = new CopyOnWriteArraySet();
    private final ac e = new ac();

    public ab(Context context, ale aleVar, j jVar, bl blVar) {
        this.a = aleVar;
        this.b = jVar;
        this.d = blVar;
        this.c = new i(context);
    }

    public final NativeAdType a() {
        return this.a.b();
    }

    public final String b() {
        return this.a.g();
    }

    public final void c() {
        this.c.a(this.c.a(Collections.singletonList(this.a)), new k() { // from class: com.yandex.mobile.ads.nativeads.ab.1
            @Override // com.yandex.mobile.ads.nativeads.k
            public final void a(Map<String, Bitmap> map) {
                ab.this.d.a();
                for (NativeAdImageLoadingListener nativeAdImageLoadingListener : ab.this.f) {
                    if (nativeAdImageLoadingListener != null) {
                        nativeAdImageLoadingListener.onFinishLoadingImages();
                    }
                }
            }
        });
    }

    final void a(NativeAdImageLoadingListener nativeAdImageLoadingListener) {
        this.f.add(nativeAdImageLoadingListener);
    }

    final void b(NativeAdImageLoadingListener nativeAdImageLoadingListener) {
        this.f.remove(nativeAdImageLoadingListener);
    }

    private static <T> T a(akx<T> akxVar) {
        if (akxVar != null) {
            return akxVar.c();
        }
        return null;
    }

    public final NativeAdAssets d() {
        m mVar = new m();
        List<akx> listC = this.a.c();
        HashMap map = new HashMap();
        for (akx akxVar : listC) {
            map.put(akxVar.a(), akxVar);
        }
        ald aldVar = (ald) a((akx) map.get("media"));
        mVar.a((String) a((akx) map.get("age")));
        mVar.b((String) a((akx) map.get(TtmlNode.TAG_BODY)));
        mVar.a(a((akx) map.get("feedback")) != null);
        mVar.c((String) a((akx) map.get("call_to_action")));
        mVar.a((aky) a((akx) map.get("close_button")));
        mVar.d((String) a((akx) map.get(Constants.RequestParameters.DOMAIN)));
        mVar.a((ala) a((akx) map.get("favicon")), this.b);
        mVar.b((ala) a((akx) map.get(InMobiNetworkValues.ICON)), this.b);
        NativeAdMedia nativeAdMedia = null;
        mVar.c(aldVar != null ? aldVar.c() : null, this.b);
        if (aldVar != null) {
            alh alhVarB = aldVar.b();
            alc alcVarA = aldVar.a();
            if (alhVarB != null) {
                nativeAdMedia = new NativeAdMedia(apj.a(alhVarB.a()));
            } else if (alcVarA != null) {
                nativeAdMedia = new NativeAdMedia(alcVarA.b());
            }
        }
        mVar.a(nativeAdMedia);
        mVar.e((String) a((akx) map.get("price")));
        mVar.f((String) a((akx) map.get(InMobiNetworkValues.RATING)));
        mVar.g((String) a((akx) map.get("review_count")));
        mVar.h((String) a((akx) map.get("sponsored")));
        mVar.i((String) a((akx) map.get("title")));
        mVar.j((String) a((akx) map.get("warning")));
        return mVar;
    }
}
