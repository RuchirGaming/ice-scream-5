package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class et {
    private final dv a = new dv();
    private final ka b;
    private final hg c;
    private final eu d;
    private a e;
    private kc.a f;
    private long g;

    et(Context context, hg hgVar, ev evVar) {
        this.c = hgVar;
        this.b = ka.a(context);
        this.d = evVar != null ? new eu(context, hgVar, evVar) : null;
    }

    public enum a {
        BROWSER("browser"),
        WEBVIEW(Constants.ParametersKeys.WEB_VIEW);

        final String c;

        a(String str) {
            this.c = str;
        }
    }

    public final void a(kc.a aVar) {
        this.f = aVar;
    }

    final void b(a aVar) {
        String str;
        if (this.g == 0 || this.e != aVar) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        if (jCurrentTimeMillis < 1000) {
            str = "<1";
        } else if (jCurrentTimeMillis > 1000 && jCurrentTimeMillis <= 2000) {
            str = "1-2";
        } else if (jCurrentTimeMillis > 2000 && jCurrentTimeMillis <= 3000) {
            str = "2-3";
        } else if (jCurrentTimeMillis > 3000 && jCurrentTimeMillis <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            str = "3-5";
        } else if (jCurrentTimeMillis > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && jCurrentTimeMillis <= 10000) {
            str = "5-10";
        } else if (jCurrentTimeMillis <= 10000 || jCurrentTimeMillis > 15000) {
            str = (jCurrentTimeMillis <= 15000 || jCurrentTimeMillis > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) ? ">20" : "15-20";
        } else {
            str = "10-15";
        }
        HashMap map = new HashMap();
        map.put("type", aVar.c);
        map.put("ad_type", this.c.a().a());
        map.put("block_id", this.c.d());
        map.put(TJAdUnitConstants.String.INTERVAL, str);
        map.putAll(dv.a(this.c.c()));
        kc.a aVar2 = this.f;
        if (aVar2 != null) {
            map.putAll(aVar2.a());
        }
        this.b.a(new kc(kc.b.RETURNED_TO_APP, map));
        String str2 = aVar.c;
        eu euVar = this.d;
        if (euVar != null) {
            euVar.a(jCurrentTimeMillis);
        }
        this.g = 0L;
        this.e = null;
    }

    final void a(a aVar) {
        this.g = System.currentTimeMillis();
        this.e = aVar;
    }
}
