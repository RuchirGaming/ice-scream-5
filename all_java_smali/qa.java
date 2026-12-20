package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qa implements qf {
    private final qe a = new qe();
    private final long b;
    private final long c;
    private final qh d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    public qa(qh qhVar, long j, long j2, long j3, long j4, boolean z) {
        xu.a(j >= 0 && j2 > j);
        this.d = qhVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    @Override // com.yandex.mobile.ads.impl.qf
    public final long a(oc ocVar) throws InterruptedException, IOException {
        long jA;
        long j;
        int i = this.e;
        if (i == 0) {
            long jC = ocVar.c();
            this.g = jC;
            this.e = 1;
            long j2 = this.c - 65307;
            if (j2 > jC) {
                return j2;
            }
        } else if (i != 1) {
            if (i == 2) {
                if (this.i == this.j) {
                    jA = -1;
                    j = -1;
                } else {
                    long jC2 = ocVar.c();
                    if (!a(ocVar, this.j)) {
                        jA = this.i;
                        if (jA == jC2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j = -1;
                    } else {
                        this.a.a(ocVar, false);
                        ocVar.a();
                        long j3 = this.h - this.a.c;
                        int i2 = this.a.h + this.a.i;
                        if (0 > j3 || j3 >= 72000) {
                            if (j3 < 0) {
                                this.j = jC2;
                                this.l = this.a.c;
                            } else {
                                this.i = ocVar.c() + ((long) i2);
                                this.k = this.a.c;
                            }
                            long j4 = this.j;
                            long j5 = this.i;
                            if (j4 - j5 < 100000) {
                                this.j = j5;
                                j = -1;
                                jA = j5;
                            } else {
                                long jC3 = ocVar.c() - (((long) i2) * (j3 <= 0 ? 2L : 1L));
                                long j6 = this.j;
                                long j7 = this.i;
                                jA = yw.a(((j3 * (j6 - j7)) / (this.l - this.k)) + jC3, j7, j6 - 1);
                                j = -1;
                            }
                        } else {
                            jA = -1;
                            j = -1;
                        }
                    }
                }
                if (jA != j) {
                    return jA;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            b(ocVar);
            this.e = 4;
            return -(this.k + 2);
        }
        if (a(ocVar, this.c)) {
            this.a.a();
            while ((this.a.b & 4) != 4 && ocVar.c() < this.c) {
                this.a.a(ocVar, false);
                ocVar.b(this.a.h + this.a.i);
            }
            this.f = this.a.c;
            this.e = 4;
            return this.g;
        }
        throw new EOFException();
    }

    @Override // com.yandex.mobile.ads.impl.qf
    public final void a(long j) {
        this.h = yw.a(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }

    private void b(oc ocVar) throws InterruptedException, IOException {
        this.a.a(ocVar, false);
        while (this.a.c <= this.h) {
            ocVar.b(this.a.h + this.a.i);
            this.i = ocVar.c();
            this.k = this.a.c;
            this.a.a(ocVar, false);
        }
        ocVar.a();
    }

    private boolean a(oc ocVar, long j) throws InterruptedException, IOException {
        int i;
        long jMin = Math.min(j + 3, this.c);
        int iC = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i2 = 0;
            if (ocVar.c() + ((long) iC) > jMin && (iC = (int) (jMin - ocVar.c())) < 4) {
                return false;
            }
            ocVar.b(bArr, 0, iC, false);
            while (true) {
                i = iC - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        ocVar.b(i2);
                        return true;
                    }
                    i2++;
                }
            }
            ocVar.b(i);
        }
    }

    private final class a implements on {
        @Override // com.yandex.mobile.ads.impl.on
        public final boolean a() {
            return true;
        }

        private a() {
        }

        /* synthetic */ a(qa qaVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final on.a a(long j) {
            return new on.a(new oo(j, yw.a((qa.this.b + ((qa.this.d.b(j) * (qa.this.c - qa.this.b)) / qa.this.f)) - 30000, qa.this.b, qa.this.c - 1)));
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final long b() {
            return qa.this.d.a(qa.this.f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qf
    public final /* synthetic */ on a() {
        if (this.f != 0) {
            return new a(this, (byte) 0);
        }
        return null;
    }
}
