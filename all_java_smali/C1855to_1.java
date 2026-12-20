package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1855to implements InterfaceC1778qo {
    private final Context a;
    private final C1657lz b;

    public C1855to(Context context) {
        this(context, new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1778qo
    public List<C1803ro> a() {
        ArrayList arrayList = new ArrayList();
        C1657lz c1657lz = this.b;
        Context context = this.a;
        PackageInfo packageInfoB = c1657lz.b(context, context.getPackageName(), 4096);
        if (packageInfoB != null) {
            int i = 0;
            while (true) {
                String[] strArr = packageInfoB.requestedPermissions;
                if (i >= strArr.length) {
                    break;
                }
                String str = strArr[i];
                if ((packageInfoB.requestedPermissionsFlags[i] & 2) != 0) {
                    arrayList.add(new C1803ro(str, true));
                } else {
                    arrayList.add(new C1803ro(str, false));
                }
                i++;
            }
        }
        return arrayList;
    }

    public C1855to(Context context, C1657lz c1657lz) {
        this.a = context;
        this.b = c1657lz;
    }
}
