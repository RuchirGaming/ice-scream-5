package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pd implements InterfaceC1499gb, Y.a {
    private static final EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> a;
    private final Context b;
    private final Ij c;
    private final Xt d;
    private final Bc e;
    private final Ee f;
    private final Jc g;
    private final Rc h;
    private final C1498ga i;
    private volatile C1419db j;
    private IIdentifierCallback k;

    static {
        EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> enumMap = new EnumMap<>(IIdentifierCallback.Reason.class);
        a = enumMap;
        enumMap.put(IIdentifierCallback.Reason.UNKNOWN, AppMetricaDeviceIDListener.Reason.UNKNOWN);
        a.put(IIdentifierCallback.Reason.INVALID_RESPONSE, AppMetricaDeviceIDListener.Reason.INVALID_RESPONSE);
        a.put(IIdentifierCallback.Reason.NETWORK, AppMetricaDeviceIDListener.Reason.NETWORK);
    }

    Pd(Context context, Jd jd) {
        this(context.getApplicationContext(), jd, new Ij(C1616kl.a(context.getApplicationContext()).a()));
    }

    public Ja b(com.yandex.metrica.o oVar) {
        return this.g.b(oVar);
    }

    public C1419db c() {
        return this.j;
    }

    public Jc d() {
        return this.g;
    }

    public String e() {
        return this.d.a();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void setStatisticsSending(boolean z) {
        this.j.setStatisticsSending(z);
    }

    public String b() {
        return this.d.b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void c(String str, String str2) {
        this.j.c(str, str2);
    }

    private void b(com.yandex.metrica.u uVar) {
        if (uVar != null) {
            this.d.a(uVar.d);
            this.d.a(uVar.b);
            this.d.a(uVar.c);
            if (C1818sd.a((Object) uVar.c)) {
                this.d.b(Rr.API.e);
            }
        }
    }

    public void a(com.yandex.metrica.u uVar) {
        Wx wxB = Mx.b(uVar.apiKey);
        Jx jxA = Mx.a(uVar.apiKey);
        boolean zD = this.i.d();
        if (this.j == null) {
            this.d.a(wxB);
            b(uVar);
            this.f.a(uVar);
            a(uVar, zD);
            Log.i("AppMetrica", "Activate AppMetrica with APIKey " + C1818sd.a(uVar.apiKey));
            if (Cx.c(uVar.logs)) {
                wxB.f();
                jxA.f();
                Mx.b().f();
                Mx.a().f();
                return;
            }
            wxB.e();
            jxA.e();
            Mx.b().e();
            Mx.a().e();
            return;
        }
        if (wxB.c()) {
            wxB.c("Appmetrica already has been activated!");
        }
    }

    private Pd(Context context, Jd jd, Ij ij) {
        this(context, jd, ij, new K(context), new Qd(), L.d());
    }

    Pd(Context context, Jd jd, Ij ij, K k, Qd qd, L l) {
        this.b = context;
        this.c = ij;
        Handler handlerC = jd.c();
        this.f = qd.a(this.b, qd.a(handlerC, this));
        this.i = l.c();
        Rc rcA = qd.a(this.f, this.b, jd.b());
        this.h = rcA;
        this.i.a(rcA);
        k.a(this.b);
        Xt xtA = qd.a(this.b, this.h, this.c, handlerC);
        this.d = xtA;
        this.h.a(xtA);
        this.e = qd.a(this.h, this.c, l.b().b());
        this.g = qd.a(this.b, this.f, this.h, handlerC, this.d);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void b(boolean z) {
        this.j.b(z);
    }

    @Override // com.yandex.metrica.impl.ob.Y.a
    public void a(int i, Bundle bundle) {
        this.d.a(i, bundle);
    }

    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.e.a(deferredDeeplinkParametersListener);
    }

    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.e.a(deferredDeeplinkListener);
    }

    public void a(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        Od od = new Od(this, appMetricaDeviceIDListener);
        this.k = od;
        this.d.a(od, Collections.singletonList("appmetrica_device_id_hash"), this.f.a());
    }

    public void a(com.yandex.metrica.o oVar) {
        this.g.a(oVar);
    }

    @Deprecated
    public void a(String str) {
        this.e.a(str);
    }

    public void a(IIdentifierCallback iIdentifierCallback, List<String> list) {
        this.d.a(iIdentifierCallback, list, this.f.a());
    }

    private void a(com.yandex.metrica.u uVar, boolean z) {
        this.h.a(uVar.locationTracking, uVar.statisticsSending, (Boolean) null);
        this.j = this.g.a(uVar, z, this.c);
        this.d.d();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void a(Location location) {
        this.j.a(location);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1499gb
    public void a(boolean z) {
        this.j.a(z);
    }
}
