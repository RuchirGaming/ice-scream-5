package com.yandex.mobile.ads.impl;

import com.my.target.ads.Reward;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum he implements hc {
    DEFAULT(Reward.DEFAULT),
    LOADING("loading"),
    HIDDEN("hidden");

    private final String d;

    he(String str) {
        this.d = str;
    }

    @Override // com.yandex.mobile.ads.impl.hc
    public final String a() {
        return String.format("state: %s", JSONObject.quote(this.d));
    }
}
