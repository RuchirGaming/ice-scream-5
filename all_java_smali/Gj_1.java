package com.yandex.metrica.impl.ob;

import android.util.SparseArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Gj {
    private static volatile SparseArray<Io> a = new SparseArray<>();

    Gj() {
    }

    synchronized String a(int i) {
        if (a.get(i) == null) {
            a.put(i, new Io("EVENT_NUMBER_OF_TYPE_" + i));
        }
        return a.get(i).a();
    }
}
