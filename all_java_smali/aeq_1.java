package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aeq implements aei {
    private final aet a;
    private final aeh b;
    private aei c;

    public aeq(aeh aehVar) {
        this.b = aehVar;
        aehVar.a(this);
        this.a = new aet();
    }

    public final void a(aei aeiVar) {
        this.c = aeiVar;
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.aeq$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[aes.a().length];
            a = iArr;
            try {
                iArr[aes.a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[aes.b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[aes.e - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[aes.d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[aes.c - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public final void d() {
        aei aeiVar;
        int i = AnonymousClass1.a[this.a.a() - 1];
        if (i == 1) {
            this.b.f();
            return;
        }
        if (i != 2) {
            if (i == 3 && (aeiVar = this.c) != null) {
                aeiVar.c();
                return;
            }
            return;
        }
        aei aeiVar2 = this.c;
        if (aeiVar2 != null) {
            aeiVar2.a();
        }
    }

    public final void e() {
        int i = AnonymousClass1.a[this.a.a() - 1];
        if (i == 1) {
            this.b.f();
            return;
        }
        if (i == 2) {
            this.a.a(aes.c);
            this.b.g();
            return;
        }
        if (i == 3) {
            aei aeiVar = this.c;
            if (aeiVar != null) {
                aeiVar.c();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            this.b.j();
        } else {
            aei aeiVar2 = this.c;
            if (aeiVar2 != null) {
                aeiVar2.b();
            }
        }
    }

    public final void f() {
        int i = AnonymousClass1.a[this.a.a() - 1];
        if (i == 2 || i == 5) {
            this.b.h();
        }
    }

    public final void g() {
        int i = AnonymousClass1.a[this.a.a() - 1];
        if (i == 1 || i == 2 || i == 5) {
            this.b.i();
        }
    }

    public final void h() {
        int i = AnonymousClass1.a[this.a.a() - 1];
        if (i == 1) {
            this.b.f();
            return;
        }
        if (i == 3) {
            aei aeiVar = this.c;
            if (aeiVar != null) {
                aeiVar.c();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            this.b.j();
        } else {
            aei aeiVar2 = this.c;
            if (aeiVar2 != null) {
                aeiVar2.b();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.aei
    public final void a() {
        this.a.a(aes.b);
        aei aeiVar = this.c;
        if (aeiVar != null) {
            aeiVar.a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aei
    public final void b() {
        this.a.a(aes.d);
        aei aeiVar = this.c;
        if (aeiVar != null) {
            aeiVar.b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aei
    public final void c() {
        this.a.a(aes.e);
        aei aeiVar = this.c;
        if (aeiVar != null) {
            aeiVar.c();
        }
    }
}
