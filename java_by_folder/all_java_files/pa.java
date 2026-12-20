package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pa implements pc {
    private final byte[] a = new byte[8];
    private final ArrayDeque<a> b = new ArrayDeque<>();
    private final pf c = new pf();
    private pb d;
    private int e;
    private int f;
    private long g;

    @Override // com.yandex.mobile.ads.impl.pc
    public final void a(pb pbVar) {
        this.d = pbVar;
    }

    @Override // com.yandex.mobile.ads.impl.pc
    public final void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    @Override // com.yandex.mobile.ads.impl.pc
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        double dLongBitsToDouble;
        int iA;
        int iA2;
        xu.b(this.d);
        while (true) {
            if (this.b.isEmpty() || ocVar.c() < this.b.peek().b) {
                byte b = 0;
                if (this.e == 0) {
                    long jA = this.c.a(ocVar, true, false, 4);
                    if (jA == -2) {
                        ocVar.a();
                        while (true) {
                            ocVar.d(this.a, 0, 4);
                            iA = pf.a(this.a[0]);
                            if (iA != -1 && iA <= 4) {
                                iA2 = (int) pf.a(this.a, iA, false);
                                if (this.d.b(iA2)) {
                                    break;
                                }
                            }
                            ocVar.b(1);
                        }
                        ocVar.b(iA);
                        jA = iA2;
                    }
                    if (jA == -1) {
                        return false;
                    }
                    this.f = (int) jA;
                    this.e = 1;
                }
                if (this.e == 1) {
                    this.g = this.c.a(ocVar, false, true, 8);
                    this.e = 2;
                }
                int iA3 = this.d.a(this.f);
                if (iA3 != 0) {
                    if (iA3 == 1) {
                        long jC = ocVar.c();
                        this.b.push(new a(this.f, this.g + jC, b));
                        this.d.a(this.f, jC, this.g);
                        this.e = 0;
                        return true;
                    }
                    if (iA3 == 2) {
                        long j = this.g;
                        if (j > 8) {
                            throw new lk("Invalid integer size: " + this.g);
                        }
                        this.d.a(this.f, a(ocVar, (int) j));
                        this.e = 0;
                        return true;
                    }
                    if (iA3 == 3) {
                        long j2 = this.g;
                        if (j2 > 2147483647L) {
                            throw new lk("String element size: " + this.g);
                        }
                        this.d.a(this.f, b(ocVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    if (iA3 == 4) {
                        this.d.a(this.f, (int) this.g, ocVar);
                        this.e = 0;
                        return true;
                    }
                    if (iA3 == 5) {
                        long j3 = this.g;
                        if (j3 != 4 && j3 != 8) {
                            throw new lk("Invalid float size: " + this.g);
                        }
                        pb pbVar = this.d;
                        int i = this.f;
                        int i2 = (int) this.g;
                        long jA2 = a(ocVar, i2);
                        if (i2 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jA2);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jA2);
                        }
                        pbVar.a(i, dLongBitsToDouble);
                        this.e = 0;
                        return true;
                    }
                    throw new lk("Invalid element type ".concat(String.valueOf(iA3)));
                }
                ocVar.b((int) this.g);
                this.e = 0;
            } else {
                this.d.c(this.b.pop().a);
                return true;
            }
        }
    }

    private long a(oc ocVar, int i) throws InterruptedException, IOException {
        ocVar.b(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.a[i2] & 255));
        }
        return j;
    }

    private static String b(oc ocVar, int i) throws InterruptedException, IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        ocVar.b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    private static final class a {
        private final int a;
        private final long b;

        /* synthetic */ a(int i, long j, byte b) {
            this(i, j);
        }

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }
}
