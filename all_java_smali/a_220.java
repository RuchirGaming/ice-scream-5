package com.fyber.inneractive.sdk.player.c.d.b;

import com.fyber.inneractive.sdk.player.c.d.g;
import com.fyber.inneractive.sdk.player.c.l;
import java.io.IOException;
import java.util.Stack;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class a implements b {
    private final byte[] a = new byte[8];
    private final Stack<C0101a> b = new Stack<>();
    private final f c = new f();
    private c d;
    private int e;
    private int f;
    private long g;

    a() {
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.b.b
    public final void a(c cVar) {
        this.d = cVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.b.b
    public final void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.b.b
    public final boolean a(g gVar) throws InterruptedException, IOException {
        String str;
        double dLongBitsToDouble;
        int iA;
        int iA2;
        byte b = 0;
        com.fyber.inneractive.sdk.player.c.k.a.b(this.d != null);
        while (true) {
            if (!this.b.isEmpty() && gVar.c() >= this.b.peek().b) {
                this.d.c(this.b.pop().a);
                return true;
            }
            if (this.e == 0) {
                long jA = this.c.a(gVar, true, false, 4);
                if (jA == -2) {
                    gVar.a();
                    while (true) {
                        gVar.c(this.a, 0, 4);
                        iA = f.a(this.a[0]);
                        if (iA != -1 && iA <= 4) {
                            iA2 = (int) f.a(this.a, iA, false);
                            if (this.d.b(iA2)) {
                                break;
                            }
                        }
                        gVar.b(1);
                    }
                    gVar.b(iA);
                    jA = iA2;
                }
                if (jA == -1) {
                    return false;
                }
                this.f = (int) jA;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.a(gVar, false, true, 8);
                this.e = 2;
            }
            int iA3 = this.d.a(this.f);
            if (iA3 != 0) {
                if (iA3 == 1) {
                    long jC = gVar.c();
                    this.b.add(new C0101a(this.f, this.g + jC, b));
                    this.d.a(this.f, jC, this.g);
                    this.e = 0;
                    return true;
                }
                if (iA3 == 2) {
                    long j = this.g;
                    if (j > 8) {
                        throw new l("Invalid integer size: " + this.g);
                    }
                    this.d.a(this.f, a(gVar, (int) j));
                    this.e = 0;
                    return true;
                }
                if (iA3 == 3) {
                    long j2 = this.g;
                    if (j2 > 2147483647L) {
                        throw new l("String element size: " + this.g);
                    }
                    c cVar = this.d;
                    int i = this.f;
                    int i2 = (int) j2;
                    if (i2 == 0) {
                        str = "";
                    } else {
                        byte[] bArr = new byte[i2];
                        gVar.b(bArr, 0, i2);
                        str = new String(bArr);
                    }
                    cVar.a(i, str);
                    this.e = 0;
                    return true;
                }
                if (iA3 == 4) {
                    this.d.a(this.f, (int) this.g, gVar);
                    this.e = 0;
                    return true;
                }
                if (iA3 == 5) {
                    long j3 = this.g;
                    if (j3 != 4 && j3 != 8) {
                        throw new l("Invalid float size: " + this.g);
                    }
                    c cVar2 = this.d;
                    int i3 = this.f;
                    int i4 = (int) this.g;
                    long jA2 = a(gVar, i4);
                    if (i4 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jA2);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jA2);
                    }
                    cVar2.a(i3, dLongBitsToDouble);
                    this.e = 0;
                    return true;
                }
                throw new l("Invalid element type " + iA3);
            }
            gVar.b((int) this.g);
            this.e = 0;
        }
    }

    private long a(g gVar, int i) throws InterruptedException, IOException {
        gVar.b(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.a[i2] & 255));
        }
        return j;
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.d.b.a$a, reason: collision with other inner class name */
    private static final class C0101a {
        final int a;
        final long b;

        /* synthetic */ C0101a(int i, long j, byte b) {
            this(i, j);
        }

        private C0101a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }
}
