package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class jk {
    private static final Object a = new Object();
    private static volatile jk b;
    private final Context c;
    private final jn d = new jn();
    private final jm e = new jm();

    private jk(Context context) {
        this.c = context.getApplicationContext();
    }

    public static jk a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new jk(context);
                }
            }
        }
        return b;
    }

    public final Location a() {
        Location locationA;
        synchronized (a) {
            Context context = this.c;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new jw(context));
            ht htVarA = hs.a().a(context);
            if (htVarA != null && !htVarA.j()) {
                arrayList.add(jr.a(context));
                arrayList.add(js.a(context));
            }
            locationA = jn.a(a(arrayList));
        }
        return locationA;
    }

    private static List<Location> a(List<jl> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<jl> it = list.iterator();
        while (it.hasNext()) {
            Location locationA = it.next().a();
            if (locationA != null) {
                arrayList.add(locationA);
            }
        }
        return arrayList;
    }
}
