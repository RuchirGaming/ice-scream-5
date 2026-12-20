package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.util.SparseArray;
import com.yandex.metrica.YandexMetrica;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Ob {

    interface a {
        void a(Context context);
    }

    protected abstract int a(Eo eo);

    public void a(Context context) {
        Eo eo = new Eo(context);
        int iA = a(eo);
        int iA2 = a();
        if (iA < iA2) {
            if (iA > 0) {
                a(context, iA, iA2);
            }
            a(eo, iA2);
            eo.a();
        }
    }

    protected abstract void a(Eo eo, int i);

    abstract SparseArray<a> b();

    int a() {
        return YandexMetrica.getLibraryApiLevel();
    }

    private void a(Context context, int i, int i2) {
        SparseArray<a> sparseArrayB = b();
        while (true) {
            i++;
            if (i > i2) {
                return;
            }
            a aVar = sparseArrayB.get(i);
            if (aVar != null) {
                aVar.a(context);
            }
        }
    }
}
