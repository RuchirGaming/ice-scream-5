package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1537hm<T> {
    private final C1657lz a;
    private final String b;
    private final String c;
    private final ServiceConnectionC1510gm d;
    private final InterfaceC1656ly<IBinder, T> e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hm$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public C1537hm(Intent intent, InterfaceC1656ly<IBinder, T> interfaceC1656ly, String str) {
        this(new ServiceConnectionC1510gm(intent, str), interfaceC1656ly, String.format("[AdInServiceConnectionController-%s]", str), str, new C1657lz());
    }

    public T a(Context context) throws a {
        if (this.a.d(context, this.d.b(), 0) == null) {
            throw new a("could not resolve " + this.c + " services");
        }
        IBinder iBinderA = this.d.a();
        if (iBinderA == null) {
            try {
                if (this.d.a(context)) {
                    iBinderA = this.d.a(3000L);
                }
            } catch (Throwable unused) {
            }
        }
        if (iBinderA != null) {
            return this.e.apply(iBinderA);
        }
        throw new a("could not bind to " + this.c + " services");
    }

    public void b(Context context) {
        try {
            this.d.b(context);
        } catch (Throwable unused) {
        }
    }

    C1537hm(ServiceConnectionC1510gm serviceConnectionC1510gm, InterfaceC1656ly<IBinder, T> interfaceC1656ly, String str, String str2, C1657lz c1657lz) {
        this.a = c1657lz;
        this.b = str;
        this.c = str2;
        this.d = serviceConnectionC1510gm;
        this.e = interfaceC1656ly;
    }
}
