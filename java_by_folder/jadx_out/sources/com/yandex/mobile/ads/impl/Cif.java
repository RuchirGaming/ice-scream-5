package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yandex.metrica.IIdentifierCallback;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.if, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Cif implements IIdentifierCallback, ig {
    private static final List<String> a = Arrays.asList("yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id");
    private static final long b = jy.b;
    private static final Object c = new Object();
    private static volatile ig d;
    private final Context e;
    private final ib f = new ib();
    private final WeakHashMap<ie, Object> g = new WeakHashMap<>();
    private final Handler h = new Handler(Looper.getMainLooper());
    private final ii i = new ii();
    private final ic j = new ic();
    private ih k;
    private boolean l;

    private Cif(Context context) {
        this.e = context.getApplicationContext();
        ka.a(context);
    }

    public static ig a(Context context) {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new Cif(context.getApplicationContext());
                }
            }
        }
        return d;
    }

    @Override // com.yandex.mobile.ads.impl.ig
    public final void a(ie ieVar) {
        synchronized (c) {
            if (this.k != null && ii.a(this.k)) {
                ieVar.a(this.k);
            } else {
                this.g.put(ieVar, null);
                try {
                    if (!this.l) {
                        this.l = true;
                        this.h.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.if.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ic unused = Cif.this.j;
                                ic.a();
                                Cif.this.a();
                            }
                        }, b);
                        Context context = this.e;
                        List<String> list = a;
                        if (km.b(com.yandex.metrica.p.class, "a", context, this, list)) {
                            try {
                                com.yandex.metrica.p.a(context, this, list);
                            } catch (Throwable unused) {
                                com.yandex.metrica.p.a(this, list);
                            }
                        } else {
                            com.yandex.metrica.p.a(this, list);
                        }
                    }
                } catch (Throwable unused2) {
                    ic.b();
                    a();
                }
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ig
    public final void b(ie ieVar) {
        synchronized (c) {
            this.g.remove(ieVar);
        }
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onReceive(Map<String, String> map) {
        synchronized (c) {
            if (map == null) {
                ic.c();
                a();
            } else {
                ih ihVar = new ih(map.get("yandex_mobile_metrica_get_ad_url"), map.get("yandex_mobile_metrica_device_id"), map.get("yandex_mobile_metrica_uuid"));
                this.k = ihVar;
                synchronized (c) {
                    b();
                    Iterator<ie> it = this.g.keySet().iterator();
                    while (it.hasNext()) {
                        it.next().a(ihVar);
                    }
                    this.g.clear();
                }
            }
        }
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onRequestError(IIdentifierCallback.Reason reason) {
        ic.a(reason);
        synchronized (c) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (c) {
            b();
            ih ihVar = this.k != null ? this.k : new ih(null, null, null);
            Iterator<ie> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(ihVar);
            }
            this.g.clear();
        }
    }

    private void b() {
        this.h.removeCallbacksAndMessages(null);
        this.l = false;
    }
}
