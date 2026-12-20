package com.tapjoy.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dc {
    private static dc c = new dc();
    public final ArrayList<cx> a = new ArrayList<>();
    public final ArrayList<cx> b = new ArrayList<>();

    private dc() {
    }

    public static dc a() {
        return c;
    }

    public final boolean b() {
        return this.b.size() > 0;
    }
}
