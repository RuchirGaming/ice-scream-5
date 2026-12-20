package com.yandex.metrica.impl.ob;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mt {
    public final String a;
    public final String b;
    public final String c;
    public final List<Pair<String, String>> d;
    public final Long e;
    public final List<a> f;

    public enum a {
        WIFI,
        CELL
    }

    public Mt(String str, String str2, String str3, List<Pair<String, String>> list, Long l, List<a> list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = Collections.unmodifiableList(list);
        this.e = l;
        this.f = list2;
    }
}
