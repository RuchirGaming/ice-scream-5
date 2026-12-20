package com.yandex.mobile.ads.impl;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ang implements and<alh> {
    private final avp<apm> b;
    private final amc a = new amc();
    private final auq c = new auq();

    public ang(Context context) {
        this.b = new avp<>(context, new apc());
    }

    private atf a(String str) {
        try {
            return this.c.a(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.and
    public final /* synthetic */ alh a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        atf atfVarA = a(amc.a(jSONObject, "vast"));
        if (atfVarA == null) {
            throw new com.yandex.mobile.ads.nativeads.af("Invalid VAST in response");
        }
        avo<T> avoVarA = this.b.a(atfVarA.b());
        if (avoVarA != 0) {
            return new alh(avoVarA);
        }
        throw new com.yandex.mobile.ads.nativeads.af("Invalid VAST in response");
    }
}
