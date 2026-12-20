package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.impl.ob.C1476ff.a;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1503gf extends Se {
    public C1503gf(Context context, Le le, Ge.a aVar, AbstractC1518gu abstractC1518gu, C1411cu c1411cu, C1650ls.e eVar, Gy gy, int i) {
        super(context, le, aVar, abstractC1518gu, c1411cu, eVar, gy, i);
    }

    public Tb a(C1476ff c1476ff) {
        return new Tb(c1476ff);
    }

    public Yr b(C1476ff c1476ff) {
        Sr sr = new Sr(c1476ff);
        c1476ff.getClass();
        return new Yr(sr, c1476ff.new a(), c1476ff, c1476ff);
    }

    public Sb a(Tb tb, Jj jj) {
        return new Sb(this.c, tb, jj);
    }

    public Di a(C1841ta c1841ta, InterfaceC1602jy<File> interfaceC1602jy) {
        Context context = this.c;
        return new Di(context, c1841ta.b(context), interfaceC1602jy);
    }
}
