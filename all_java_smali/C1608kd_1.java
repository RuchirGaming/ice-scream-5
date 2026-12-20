package com.yandex.metrica.impl.ob;

import java.util.HashSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1608kd {
    private final a a;
    private Boolean b;
    private final HashSet<String> c = new HashSet<>();
    private final HashSet<String> d = new HashSet<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kd$a */
    public interface a {
        Boolean a();

        void a(boolean z);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kd$b */
    public static class b implements a {
        private final Mj a;

        public b(Mj mj) {
            this.a = mj;
        }

        @Override // com.yandex.metrica.impl.ob.C1608kd.a
        public void a(boolean z) {
            this.a.c(z).a();
        }

        @Override // com.yandex.metrica.impl.ob.C1608kd.a
        public Boolean a() {
            return this.a.f();
        }
    }

    public C1608kd(a aVar) {
        this.a = aVar;
        this.b = aVar.a();
    }

    private boolean e() {
        Boolean bool = this.b;
        if (bool == null) {
            return !this.c.isEmpty() || this.d.isEmpty();
        }
        return bool.booleanValue();
    }

    public synchronized void a(Boolean bool) {
        if (C1818sd.a(bool) || this.b == null) {
            Boolean boolValueOf = Boolean.valueOf(Cx.a(bool));
            this.b = boolValueOf;
            this.a.a(boolValueOf.booleanValue());
        }
    }

    public synchronized boolean b() {
        boolean zBooleanValue;
        Boolean bool = this.b;
        if (bool == null) {
            zBooleanValue = this.d.isEmpty() && this.c.isEmpty();
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return zBooleanValue;
    }

    public synchronized boolean c() {
        return e();
    }

    public synchronized boolean d() {
        return e();
    }

    public synchronized void a(String str, Boolean bool) {
        if (C1818sd.a(bool) || (!this.d.contains(str) && !this.c.contains(str))) {
            if (((Boolean) C1549hy.a((boolean) bool, true)).booleanValue()) {
                this.d.add(str);
                this.c.remove(str);
            } else {
                this.c.add(str);
                this.d.remove(str);
            }
        }
    }

    public synchronized boolean a() {
        Boolean bool;
        bool = this.b;
        return bool == null ? this.d.isEmpty() : bool.booleanValue();
    }
}
