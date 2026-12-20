package com.yandex.metrica.impl.ob;

import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1920wb implements InterfaceC1606kb {
    private Gy a;
    private InterfaceC1606kb b;

    public C1920wb(InterfaceC1606kb interfaceC1606kb) {
        this(Ba.g().p().d(), interfaceC1606kb);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void b(Intent intent) {
        this.a.execute(new C1765qb(this, intent));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void c(Intent intent) {
        this.a.execute(new C1816sb(this, intent));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void d(Bundle bundle) {
        this.a.execute(new C1894vb(this, bundle));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void onCreate() {
        this.a.execute(new C1687nb(this));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void onDestroy() {
        this.a.execute(new C1842tb(this));
    }

    C1920wb(Gy gy, InterfaceC1606kb interfaceC1606kb) {
        this.a = gy;
        this.b = interfaceC1606kb;
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent, int i) {
        this.a.execute(new C1713ob(this, intent, i));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void b(Bundle bundle) {
        this.a.execute(new C1660mb(this, bundle));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void c(Bundle bundle) {
        this.a.execute(new C1633lb(this, bundle));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent, int i, int i2) {
        this.a.execute(new C1739pb(this, intent, i, i2));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent) {
        this.a.execute(new C1790rb(this, intent));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void a(String str, int i, String str2, Bundle bundle) {
        this.a.execute(new C1868ub(this, str, i, str2, bundle));
    }
}
