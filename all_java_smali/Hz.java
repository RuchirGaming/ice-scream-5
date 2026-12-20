package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hz implements Iz<List<Gz>> {
    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(List<Gz> list) {
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (Gz gz : list) {
            if (!gz.b()) {
                linkedList.add(gz.a());
                z = false;
            }
        }
        return z ? Gz.a(this) : Gz.a(this, TextUtils.join(", ", linkedList));
    }
}
