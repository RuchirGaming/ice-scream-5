package com.yandex.metrica;

import com.yandex.metrica.impl.ob.Gy;
import com.yandex.metrica.impl.ob.L;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a {
    private final Gy a;
    private final long b;
    private final Set<b> c;

    /* JADX INFO: renamed from: com.yandex.metrica.a$a, reason: collision with other inner class name */
    public interface InterfaceC0179a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b {
        final Gy a;
        final InterfaceC0179a b;
        private final long c;
        private boolean d = true;
        private final Runnable e = new com.yandex.metrica.b(this);

        b(InterfaceC0179a interfaceC0179a, Gy gy, long j) {
            this.b = interfaceC0179a;
            this.a = gy;
            this.c = j;
        }

        void a() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.a(this.e, this.c);
        }

        void b() {
            if (this.d) {
                this.d = false;
                this.a.a(this.e);
                this.b.a();
            }
        }
    }

    public a(long j) {
        this(j, L.d().b().b());
    }

    public synchronized void a() {
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void b() {
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    a(long j, Gy gy) {
        this.c = new HashSet();
        this.a = gy;
        this.b = j;
    }

    public synchronized void a(InterfaceC0179a interfaceC0179a, long j) {
        this.c.add(new b(interfaceC0179a, this.a, j));
    }
}
