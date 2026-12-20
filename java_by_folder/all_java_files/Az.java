package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Az implements Comparator<C1870ud> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C1870ud c1870ud, C1870ud c1870ud2) {
        return (TextUtils.equals(c1870ud.a, c1870ud2.a) && TextUtils.equals(c1870ud.b, c1870ud2.b)) ? 0 : 10;
    }
}
