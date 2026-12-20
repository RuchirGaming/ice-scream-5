package com.fyber.inneractive.sdk.player.c.d.e;

import com.fyber.inneractive.sdk.player.c.d.m;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class a implements f {
    final long a;
    final long b;
    final h c;
    long d;
    private final e e = new e();
    private int f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    public a(long j, long j2, h hVar, int i, long j3) {
        com.fyber.inneractive.sdk.player.c.k.a.a(j >= 0 && j2 > j);
        this.c = hVar;
        this.a = j;
        this.b = j2;
        if (i == j2 - j) {
            this.d = j3;
            this.f = 3;
        } else {
            this.f = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    @Override // com.fyber.inneractive.sdk.player.c.d.e.f
    public final long a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        long jMin;
        long j;
        long j2;
        int i = this.f;
        if (i == 0) {
            long jC = gVar.c();
            this.g = jC;
            this.f = 1;
            long j3 = this.b - 65307;
            if (j3 > jC) {
                return j3;
            }
        } else if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            long j4 = this.h;
            long jA = 0;
            if (j4 != 0) {
                if (this.i == this.j) {
                    j2 = this.k;
                } else {
                    long jC2 = gVar.c();
                    if (!a(gVar, this.j)) {
                        jMin = this.i;
                        if (jMin == jC2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j = 0;
                    } else {
                        this.e.a(gVar, false);
                        gVar.a();
                        long j5 = j4 - this.e.c;
                        int i2 = this.e.h + this.e.i;
                        if (j5 < 0 || j5 > 72000) {
                            if (j5 < 0) {
                                this.j = jC2;
                                this.l = this.e.c;
                            } else {
                                long j6 = i2;
                                this.i = gVar.c() + j6;
                                this.k = this.e.c;
                                if ((this.j - this.i) + j6 < 100000) {
                                    gVar.b(i2);
                                    jMin = -(this.k + 2);
                                }
                                j = 0;
                            }
                            long j7 = this.j;
                            long j8 = this.i;
                            if (j7 - j8 < 100000) {
                                this.j = j8;
                                jMin = j8;
                            } else {
                                long jC3 = gVar.c() - ((long) (i2 * (j5 <= 0 ? 2 : 1)));
                                long j9 = this.j;
                                long j10 = this.i;
                                jMin = Math.min(Math.max(jC3 + (((j9 - j10) * j5) / (this.l - this.k)), j10), this.j - 1);
                            }
                            j = 0;
                        } else {
                            gVar.b(i2);
                            j2 = this.e.c;
                        }
                    }
                    if (jMin >= j) {
                        return jMin;
                    }
                    jA = a(gVar, this.h, -(jMin + 2));
                }
                jMin = -(j2 + 2);
                j = 0;
                if (jMin >= j) {
                    return jMin;
                }
                jA = a(gVar, this.h, -(jMin + 2));
            }
            this.f = 3;
            return -(jA + 2);
        }
        if (a(gVar, this.b)) {
            this.e.a();
            while ((this.e.b & 4) != 4 && gVar.c() < this.b) {
                this.e.a(gVar, false);
                gVar.b(this.e.h + this.e.i);
            }
            this.d = this.e.c;
            this.f = 3;
            return this.g;
        }
        throw new EOFException();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.f
    public final long a_(long j) {
        int i = this.f;
        com.fyber.inneractive.sdk.player.c.k.a.a(i == 3 || i == 2);
        long jB = j == 0 ? 0L : this.c.b(j);
        this.h = jB;
        this.f = 2;
        this.i = this.a;
        this.j = this.b;
        this.k = 0L;
        this.l = this.d;
        return jB;
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.d.e.a$a, reason: collision with other inner class name */
    private class C0104a implements m {
        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final boolean d_() {
            return true;
        }

        private C0104a() {
        }

        /* synthetic */ C0104a(a aVar, byte b) {
            this();
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final long a(long j) {
            if (j != 0) {
                long jB = a.this.c.b(j);
                a aVar = a.this;
                long j2 = aVar.a + (((jB * (aVar.b - aVar.a)) / aVar.d) - 30000);
                if (j2 < aVar.a) {
                    j2 = aVar.a;
                }
                return j2 >= aVar.b ? aVar.b - 1 : j2;
            }
            return a.this.a;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final long b() {
            return a.this.c.a(a.this.d);
        }
    }

    private boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar, long j) throws InterruptedException, IOException {
        int i;
        long jMin = Math.min(j + 3, this.b);
        int iC = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i2 = 0;
            if (gVar.c() + ((long) iC) > jMin && (iC = (int) (jMin - gVar.c())) < 4) {
                return false;
            }
            gVar.b(bArr, 0, iC, false);
            while (true) {
                i = iC - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        gVar.b(i2);
                        return true;
                    }
                    i2++;
                }
            }
            gVar.b(i);
        }
    }

    private long a(com.fyber.inneractive.sdk.player.c.d.g gVar, long j, long j2) throws InterruptedException, IOException {
        this.e.a(gVar, false);
        while (this.e.c < j) {
            gVar.b(this.e.h + this.e.i);
            j2 = this.e.c;
            this.e.a(gVar, false);
        }
        gVar.a();
        return j2;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.f
    public final /* synthetic */ m a() {
        if (this.d != 0) {
            return new C0104a(this, (byte) 0);
        }
        return null;
    }
}
