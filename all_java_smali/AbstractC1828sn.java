package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1828sn<T> {
    static final long a = TimeUnit.SECONDS.toMillis(1);
    protected final Context b;
    protected final InterfaceC1752po c;
    protected final LocationListener d;
    protected final Looper e;

    public AbstractC1828sn(Context context, LocationListener locationListener, InterfaceC1752po interfaceC1752po, Looper looper) {
        this.b = context;
        this.d = locationListener;
        this.c = interfaceC1752po;
        this.e = looper;
    }

    public abstract void a();

    public abstract boolean a(T t);

    public abstract void b();
}
