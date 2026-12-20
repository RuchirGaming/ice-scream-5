package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fs {
    public final String a;
    public final List<String> b;

    public Fs(String str, List<String> list) {
        this.a = str;
        this.b = list;
    }

    public String toString() {
        return "SdkItem{name='" + this.a + "', classes=" + this.b + '}';
    }
}
