package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.yandex.mobile.ads.impl.ale;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aw extends o implements ax {
    public aw(Context context, ale aleVar, ab abVar, j jVar, d dVar) {
        super(context, aleVar, abVar, jVar, dVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.bg
    protected final List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("age");
        arrayList.add(TtmlNode.TAG_BODY);
        arrayList.add("call_to_action");
        arrayList.add(InMobiNetworkValues.ICON);
        arrayList.add(InMobiNetworkValues.RATING);
        arrayList.add("sponsored");
        arrayList.add("title");
        return arrayList;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAppInstallAd
    public final void bindAppInstallAd(NativeAppInstallAdView nativeAppInstallAdView) throws NativeAdException {
        if (nativeAppInstallAdView != null) {
            nativeAppInstallAdView.a(this);
            a(nativeAppInstallAdView, new ay());
        }
    }
}
