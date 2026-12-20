package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sc extends ku implements Handler.Callback {
    private final rz a;
    private final sb b;
    private final Handler c;
    private final sa d;
    private final rx[] e;
    private final long[] f;
    private int g;
    private int h;
    private ry i;
    private boolean j;
    private long k;

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean x() {
        return true;
    }

    public sc(sb sbVar, Looper looper) {
        this(sbVar, looper, rz.a);
    }

    private sc(sb sbVar, Looper looper, rz rzVar) {
        super(4);
        this.b = (sb) xu.b(sbVar);
        this.c = looper == null ? null : yw.a(looper, (Handler.Callback) this);
        this.a = (rz) xu.b(rzVar);
        this.d = new sa();
        this.e = new rx[5];
        this.f = new long[5];
    }

    @Override // com.yandex.mobile.ads.impl.lq
    public final int a(le leVar) {
        if (this.a.a(leVar)) {
            return (a((nm<?>) null, leVar.l) ? 4 : 2) | 0 | 0;
        }
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(le[] leVarArr, long j) {
        this.i = this.a.b(leVarArr[0]);
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(long j, boolean z) {
        z();
        this.j = false;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(long j, long j2) {
        if (!this.j && this.h < 5) {
            this.d.a();
            lf lfVarT = t();
            int iA = a(lfVarT, (ne) this.d, false);
            if (iA == -4) {
                if (this.d.c()) {
                    this.j = true;
                } else if (!this.d.f_()) {
                    this.d.f = this.k;
                    this.d.i();
                    rx rxVarA = ((ry) yw.a(this.i)).a(this.d);
                    if (rxVarA != null) {
                        ArrayList arrayList = new ArrayList(rxVarA.a());
                        a(rxVarA, arrayList);
                        if (!arrayList.isEmpty()) {
                            rx rxVar = new rx(arrayList);
                            int i = (this.g + this.h) % 5;
                            this.e[i] = rxVar;
                            this.f[i] = this.d.d;
                            this.h++;
                        }
                    }
                }
            } else if (iA == -5) {
                this.k = ((le) xu.b(lfVarT.c)).m;
            }
        }
        if (this.h > 0) {
            long[] jArr = this.f;
            int i2 = this.g;
            if (jArr[i2] <= j) {
                rx rxVar2 = (rx) yw.a(this.e[i2]);
                Handler handler = this.c;
                if (handler != null) {
                    handler.obtainMessage(0, rxVar2).sendToTarget();
                } else {
                    a(rxVar2);
                }
                rx[] rxVarArr = this.e;
                int i3 = this.g;
                rxVarArr[i3] = null;
                this.g = (i3 + 1) % 5;
                this.h--;
            }
        }
    }

    private void a(rx rxVar, List<rx.a> list) {
        for (int i = 0; i < rxVar.a(); i++) {
            le leVarA = rxVar.a(i).a();
            if (leVarA != null && this.a.a(leVarA)) {
                ry ryVarB = this.a.b(leVarA);
                byte[] bArr = (byte[]) xu.b(rxVar.a(i).b());
                this.d.a();
                this.d.d(bArr.length);
                ((ByteBuffer) yw.a(this.d.b)).put(bArr);
                this.d.i();
                rx rxVarA = ryVarB.a(this.d);
                if (rxVarA != null) {
                    a(rxVarA, list);
                }
            } else {
                list.add(rxVar.a(i));
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void r() {
        z();
        this.i = null;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean y() {
        return this.j;
    }

    private void z() {
        Arrays.fill(this.e, (Object) null);
        this.g = 0;
        this.h = 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            a((rx) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    private void a(rx rxVar) {
        this.b.a(rxVar);
    }
}
