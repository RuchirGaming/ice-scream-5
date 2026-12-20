package com.yandex.metrica.impl.ob;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum Tt {
    UNKNOWN(0),
    NETWORK(1),
    PARSE(2);

    private int e;

    Tt(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }

    public Bundle b(Bundle bundle) {
        bundle.putInt("startup_error_key_code", a());
        return bundle;
    }

    public static Tt a(Bundle bundle) {
        if (bundle.containsKey("startup_error_key_code")) {
            return a(bundle.getInt("startup_error_key_code"));
        }
        return null;
    }

    private static Tt a(int i) {
        Tt tt = UNKNOWN;
        if (i != 1) {
            return i != 2 ? tt : PARSE;
        }
        return NETWORK;
    }
}
