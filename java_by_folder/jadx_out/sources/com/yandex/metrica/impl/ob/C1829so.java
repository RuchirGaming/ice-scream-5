package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Build;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.so, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1829so {
    public List<C1803ro> a(Context context, List<C1803ro> list) {
        List<C1803ro> listA = a(context).a();
        if (Dx.a(listA, list)) {
            return null;
        }
        return listA;
    }

    InterfaceC1778qo a(Context context) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C1855to(context);
        }
        return new C1933wo(context);
    }
}
