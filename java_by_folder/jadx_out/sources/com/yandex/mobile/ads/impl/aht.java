package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aht {
    private final ahs a;
    private final com.yandex.mobile.ads.nativeads.ar b;

    public aht(com.yandex.mobile.ads.nativeads.ar arVar, com.yandex.mobile.ads.nativeads.j jVar, ahu ahuVar) {
        this.b = arVar;
        this.a = new ahs(jVar, ahuVar);
    }

    public final Map<String, ahm> a() {
        HashMap map = new HashMap();
        map.put("age", ahs.a(this.b.b()));
        map.put(TtmlNode.TAG_BODY, ahs.a(this.b.c()));
        map.put("call_to_action", ahs.a(this.b.d()));
        TextView textViewE = this.b.e();
        aie aieVar = textViewE != null ? new aie(textViewE) : null;
        map.put("close_button", aieVar != null ? new aho(aieVar) : null);
        map.put(Constants.RequestParameters.DOMAIN, ahs.a(this.b.f()));
        map.put("favicon", this.a.a(this.b.g()));
        map.put("feedback", this.a.b(this.b.h()));
        map.put(InMobiNetworkValues.ICON, this.a.a(this.b.i()));
        map.put("media", this.a.a(this.b.j(), this.b.k()));
        View viewM = this.b.m();
        aik aikVar = viewM != null ? new aik(viewM) : null;
        map.put(InMobiNetworkValues.RATING, aikVar != null ? new aho(aikVar) : null);
        map.put("review_count", ahs.a(this.b.n()));
        map.put("price", ahs.a(this.b.l()));
        map.put("sponsored", ahs.a(this.b.o()));
        map.put("title", ahs.a(this.b.p()));
        map.put("warning", ahs.a(this.b.q()));
        return map;
    }
}
