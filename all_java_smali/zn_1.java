package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.RelativeLayout;
import java.io.Serializable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zn implements aac, k {
    private final RelativeLayout a;
    private final aa<String> b;
    private final Window c;
    private final n d;
    private final aae e;
    private final aan f;

    zn(Context context, RelativeLayout relativeLayout, n nVar, Window window, zr zrVar) {
        this.a = relativeLayout;
        this.c = window;
        this.d = nVar;
        this.b = zrVar.a();
        aae aaeVarB = zrVar.b();
        this.e = aaeVarB;
        aaeVarB.a(this);
        this.f = new aan(context, this.b, this.d);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void a() {
        this.c.requestFeature(1);
        this.c.addFlags(1024);
        this.c.addFlags(16777216);
        if (kk.a(28)) {
            this.c.setBackgroundDrawableResource(R.color.black);
            this.c.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        this.f.a();
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void b() {
        this.e.a(this.a);
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_tracking_parameters", (Serializable) this.e.c().b());
        this.d.a(0, bundle);
        this.d.a(5, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void d() {
        this.d.a(4, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void e() {
        this.d.a(2, null);
        this.e.d();
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void f() {
        this.d.a(3, null);
        this.e.e();
    }

    @Override // com.yandex.mobile.ads.impl.aac
    public final void h() {
        this.d.a();
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void g() {
        this.e.b();
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final boolean c() {
        return !(this.e.c().a() && this.b.D());
    }
}
