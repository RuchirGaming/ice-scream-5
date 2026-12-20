package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1933wo implements InterfaceC1778qo {
    private final Context a;
    private final String b;
    private final C1657lz c;

    public C1933wo(Context context) {
        this(context, context.getPackageName(), new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1778qo
    public List<C1803ro> a() {
        ArrayList arrayList = new ArrayList();
        PackageInfo packageInfoB = this.c.b(this.a, this.b, 4096);
        if (packageInfoB != null) {
            for (String str : packageInfoB.requestedPermissions) {
                arrayList.add(new C1803ro(str, true));
            }
        }
        return arrayList;
    }

    public C1933wo(Context context, String str, C1657lz c1657lz) {
        this.a = context;
        this.b = str;
        this.c = c1657lz;
    }
}
