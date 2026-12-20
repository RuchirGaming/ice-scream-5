package com.yandex.mobile.ads.impl;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class um implements uc {
    private final ArrayDeque<a> a = new ArrayDeque<>();
    private final ArrayDeque<ug> b;
    private final PriorityQueue<a> c;
    private a d;
    private long e;
    private long f;

    /* JADX WARN: Can't rename method to resolve collision */
    protected abstract void a(uf ufVar);

    @Override // com.yandex.mobile.ads.impl.nc
    public void d() {
    }

    protected abstract boolean e();

    protected abstract ub f();

    public um() {
        byte b2 = 0;
        for (int i = 0; i < 10; i++) {
            this.a.add(new a(b2));
        }
        this.b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new b(this, b2));
        }
        this.c = new PriorityQueue<>();
    }

    @Override // com.yandex.mobile.ads.impl.uc
    public void a(long j) {
        this.e = j;
    }

    @Override // com.yandex.mobile.ads.impl.nc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public uf a() throws ud {
        xu.b(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        a aVarPollFirst = this.a.pollFirst();
        this.d = aVarPollFirst;
        return aVarPollFirst;
    }

    @Override // com.yandex.mobile.ads.impl.nc
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(uf ufVar) throws ud {
        xu.a(ufVar == this.d);
        if (ufVar.f_()) {
            a(this.d);
        } else {
            a aVar = this.d;
            long j = this.f;
            this.f = 1 + j;
            aVar.g = j;
            this.c.add(this.d);
        }
        this.d = null;
    }

    @Override // com.yandex.mobile.ads.impl.nc
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ug b() throws ud {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && this.c.peek().d <= this.e) {
            a aVarPoll = this.c.poll();
            if (aVarPoll.c()) {
                ug ugVarPollFirst = this.b.pollFirst();
                ugVarPollFirst.b(4);
                a(aVarPoll);
                return ugVarPollFirst;
            }
            a((uf) aVarPoll);
            if (e()) {
                ub ubVarF = f();
                if (!aVarPoll.f_()) {
                    ug ugVarPollFirst2 = this.b.pollFirst();
                    ugVarPollFirst2.a(aVarPoll.d, ubVarF, Long.MAX_VALUE);
                    a(aVarPoll);
                    return ugVarPollFirst2;
                }
            }
            a(aVarPoll);
        }
        return null;
    }

    private void a(a aVar) {
        aVar.a();
        this.a.add(aVar);
    }

    protected final void a(ug ugVar) {
        ugVar.a();
        this.b.add(ugVar);
    }

    @Override // com.yandex.mobile.ads.impl.nc
    public void c() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            a(this.c.poll());
        }
        a aVar = this.d;
        if (aVar != null) {
            a(aVar);
            this.d = null;
        }
    }

    private static final class a extends uf implements Comparable<a> {
        private long g;

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(a aVar) {
            a aVar2 = aVar;
            if (c() != aVar2.c()) {
                return c() ? 1 : -1;
            }
            long j = this.d - aVar2.d;
            if (j == 0) {
                j = this.g - aVar2.g;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    private final class b extends ug {
        private b() {
        }

        /* synthetic */ b(um umVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.ug, com.yandex.mobile.ads.impl.nf
        public final void g() {
            um.this.a((ug) this);
        }
    }
}
