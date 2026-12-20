package com.fyber.inneractive.sdk.mraid;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class w extends t {
    private final com.fyber.inneractive.sdk.m.d.EnumC0092d a;

    public w(com.fyber.inneractive.sdk.m.d.EnumC0092d enumC0092d) {
        this.a = enumC0092d;
    }

    @Override // com.fyber.inneractive.sdk.mraid.t
    final String a() {
        return "placementType: '" + this.a.toString().toLowerCase() + "'";
    }
}
