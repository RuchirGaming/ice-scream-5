package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class anm {
    private final aoo a = new aoo();
    private final anl b = new anl();

    anm() {
    }

    static boolean a(Context context, List<aln> list) {
        Context contextA = aoo.a(context);
        if (contextA == null) {
            return false;
        }
        Iterator<aln> it = list.iterator();
        while (it.hasNext()) {
            if (a(contextA, it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(Context context, aln alnVar) {
        try {
            context.startActivity(anl.a(alnVar));
            return true;
        } catch (Exception unused) {
            alnVar.a();
            return false;
        }
    }
}
