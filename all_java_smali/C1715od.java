package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Ye;
import java.io.Closeable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1715od<C extends Ye> implements Closeable {
    private C a;
    final Object b = new Object();
    boolean c = false;
    private final InterfaceC1598ju d;

    public C1715od(C c, InterfaceC1598ju interfaceC1598ju) {
        this.a = c;
        this.d = interfaceC1598ju;
    }

    void a() {
    }

    void a(Zb zb) {
        Wb wbI = Ba.g().i();
        if (wbI != null) {
            wbI.c(zb);
        }
    }

    public void b() {
        synchronized (this.b) {
            if (!this.c) {
                d();
                a();
            }
        }
    }

    public C c() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.b) {
            if (!this.c) {
                a();
                this.c = true;
            }
        }
    }

    void d() {
        synchronized (this.b) {
            if (!this.c) {
                e();
            }
        }
    }

    void e() {
        this.d.a();
    }
}
