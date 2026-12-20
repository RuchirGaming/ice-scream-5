package com.my.target;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class n extends e.a {
    private final int duration;

    private n(int i) {
        this.duration = i;
    }

    public static e b(int i) {
        return new n(i);
    }

    @Override // com.my.target.e.a
    protected Map<String, String> c(a aVar, Context context) {
        Map<String, String> mapC = super.c(aVar, context);
        mapC.put(IronSourceConstants.EVENTS_DURATION, Integer.toString(this.duration));
        return mapC;
    }
}
