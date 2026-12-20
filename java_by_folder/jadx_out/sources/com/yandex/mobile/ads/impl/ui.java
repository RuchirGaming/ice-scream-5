package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ui extends ku implements Handler.Callback {
    private final Handler a;
    private final uh b;
    private final ue c;
    private final lf d;
    private boolean e;
    private boolean f;
    private int g;
    private le h;
    private uc i;
    private uf j;
    private ug k;
    private ug l;
    private int m;

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean x() {
        return true;
    }

    public ui(uh uhVar, Looper looper) {
        this(uhVar, looper, ue.a);
    }

    private ui(uh uhVar, Looper looper, ue ueVar) {
        super(3);
        this.b = (uh) xu.b(uhVar);
        this.a = looper == null ? null : yw.a(looper, (Handler.Callback) this);
        this.c = ueVar;
        this.d = new lf();
    }

    @Override // com.yandex.mobile.ads.impl.lq
    public final int a(le leVar) {
        if (this.c.a(leVar)) {
            return (a((nm<?>) null, leVar.l) ? 4 : 2) | 0 | 0;
        }
        return yh.c(leVar.i) ? 1 : 0;
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(le[] leVarArr, long j) {
        le leVar = leVarArr[0];
        this.h = leVar;
        if (this.i != null) {
            this.g = 1;
        } else {
            this.i = this.c.b(leVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(long j, boolean z) {
        this.e = false;
        this.f = false;
        D();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(long j, long j2) {
        boolean z;
        if (this.f) {
            return;
        }
        if (this.l == null) {
            this.i.a(j);
            try {
                this.l = this.i.b();
            } catch (ud e) {
                a(e);
                return;
            }
        }
        if (d_() != 2) {
            return;
        }
        if (this.k != null) {
            long jC = C();
            z = false;
            while (jC <= j) {
                this.m++;
                jC = C();
                z = true;
            }
        } else {
            z = false;
        }
        ug ugVar = this.l;
        if (ugVar != null) {
            if (ugVar.c()) {
                if (!z && C() == Long.MAX_VALUE) {
                    if (this.g == 2) {
                        B();
                    } else {
                        z();
                        this.f = true;
                    }
                }
            } else if (this.l.a <= j) {
                ug ugVar2 = this.k;
                if (ugVar2 != null) {
                    ugVar2.g();
                }
                ug ugVar3 = this.l;
                this.k = ugVar3;
                this.l = null;
                this.m = ugVar3.a(j);
                z = true;
            }
        }
        if (z) {
            a(this.k.b(j));
        }
        if (this.g == 2) {
            return;
        }
        while (!this.e) {
            try {
                if (this.j == null) {
                    uf ufVarA = this.i.a();
                    this.j = ufVarA;
                    if (ufVarA == null) {
                        return;
                    }
                }
                if (this.g == 1) {
                    this.j.a_(4);
                    this.i.a(this.j);
                    this.j = null;
                    this.g = 2;
                    return;
                }
                int iA = a(this.d, (ne) this.j, false);
                if (iA == -4) {
                    if (this.j.c()) {
                        this.e = true;
                    } else {
                        this.j.f = this.d.c.m;
                        this.j.i();
                    }
                    this.i.a(this.j);
                    this.j = null;
                } else if (iA == -3) {
                    return;
                }
            } catch (ud e2) {
                a(e2);
                return;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void r() {
        this.h = null;
        a(Collections.emptyList());
        A();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean y() {
        return this.f;
    }

    private void z() {
        this.j = null;
        this.m = -1;
        ug ugVar = this.k;
        if (ugVar != null) {
            ugVar.g();
            this.k = null;
        }
        ug ugVar2 = this.l;
        if (ugVar2 != null) {
            ugVar2.g();
            this.l = null;
        }
    }

    private void A() {
        z();
        this.i.d();
        this.i = null;
        this.g = 0;
    }

    private void B() {
        A();
        this.i = this.c.b(this.h);
    }

    private long C() {
        int i = this.m;
        if (i == -1 || i >= this.k.b()) {
            return Long.MAX_VALUE;
        }
        return this.k.a(this.m);
    }

    private void a(List<ty> list) {
        Handler handler = this.a;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            b(list);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            b((List<ty>) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    private void b(List<ty> list) {
        this.b.a(list);
    }

    private void a(ud udVar) {
        ye.b("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.h, udVar);
        D();
    }

    private void D() {
        a(Collections.emptyList());
        if (this.g != 0) {
            B();
        } else {
            z();
            this.i.c();
        }
    }
}
