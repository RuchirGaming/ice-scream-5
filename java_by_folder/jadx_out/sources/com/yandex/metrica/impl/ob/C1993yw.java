package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1993yw implements InterfaceC1838sx {
    private final com.yandex.metrica.uiaccessor.b a;
    private final C1864tx.a b;
    private final InterfaceC1844td c;
    private final C2020zx d;

    C1993yw(InterfaceC1602jy<Activity> interfaceC1602jy, InterfaceC1844td interfaceC1844td) {
        this(new C1864tx.a(), interfaceC1602jy, interfaceC1844td, new C1786qw(), new C2020zx());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1838sx
    public void a(Activity activity, long j) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1838sx
    public void a(Activity activity, boolean z) {
        if (z) {
            return;
        }
        try {
            this.a.b(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public boolean a(Xw xw) {
        return false;
    }

    C1993yw(C1864tx.a aVar, InterfaceC1602jy<Activity> interfaceC1602jy, InterfaceC1844td interfaceC1844td, C1786qw c1786qw, C2020zx c2020zx) {
        this.b = aVar;
        this.c = interfaceC1844td;
        this.a = c1786qw.a(interfaceC1602jy);
        this.d = c2020zx;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public void a(long j, Activity activity, Uw uw, List<C1628kx> list, Xw xw, C1654lw c1654lw) {
        Zw zw;
        Zw zw2;
        if (xw.b && (zw2 = xw.f) != null) {
            this.c.a(this.d.a(activity, uw, zw2, c1654lw.b(), j));
        }
        if (!xw.d || (zw = xw.h) == null) {
            return;
        }
        this.c.b(this.d.a(activity, uw, zw, c1654lw.d(), j));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public void a(Throwable th, C1812rx c1812rx) {
        this.b.a(c1812rx).a("ui_parsing", th);
    }

    public void a(Activity activity) {
        try {
            this.a.a(activity);
        } catch (Throwable unused) {
        }
    }
}
