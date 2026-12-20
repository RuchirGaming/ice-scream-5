package com.yandex.metrica.impl.ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Xp extends AbstractC1443e {
    public int b;
    public q c;
    public o d;
    public p e;
    public b f;
    public h g;

    public static final class a extends AbstractC1443e {
        private static volatile a[] b;
        public byte[] c;
        public e d;

        public a() {
            d();
        }

        public static a[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new a[0];
                    }
                }
            }
            return b;
        }

        public a d() {
            this.c = C1497g.h;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(1, this.c);
            }
            e eVar = this.d;
            if (eVar != null) {
                c1363b.b(2, eVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.c, C1497g.h)) {
                iA += C1363b.a(1, this.c);
            }
            e eVar = this.d;
            return eVar != null ? iA + C1363b.a(2, eVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.e();
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new e();
                    }
                    c1336a.a(this.d);
                }
            }
        }
    }

    public static final class b extends AbstractC1443e {
        public c b;

        public b() {
            d();
        }

        public b d() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c cVar = this.b;
            if (cVar != null) {
                c1363b.b(1, cVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            c cVar = this.b;
            return cVar != null ? iA + C1363b.a(1, cVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 10) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.b == null) {
                        this.b = new c();
                    }
                    c1336a.a(this.b);
                }
            }
        }
    }

    public static final class c extends AbstractC1443e {
        public k b;
        public m c;
        public e d;
        public j e;

        public c() {
            d();
        }

        public c d() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            k kVar = this.b;
            if (kVar != null) {
                c1363b.b(1, kVar);
            }
            m mVar = this.c;
            if (mVar != null) {
                c1363b.b(2, mVar);
            }
            e eVar = this.d;
            if (eVar != null) {
                c1363b.b(3, eVar);
            }
            j jVar = this.e;
            if (jVar != null) {
                c1363b.b(4, jVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            k kVar = this.b;
            if (kVar != null) {
                iA += C1363b.a(1, kVar);
            }
            m mVar = this.c;
            if (mVar != null) {
                iA += C1363b.a(2, mVar);
            }
            e eVar = this.d;
            if (eVar != null) {
                iA += C1363b.a(3, eVar);
            }
            j jVar = this.e;
            return jVar != null ? iA + C1363b.a(4, jVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public c a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new k();
                    }
                    c1336a.a(this.b);
                } else if (iR == 18) {
                    if (this.c == null) {
                        this.c = new m();
                    }
                    c1336a.a(this.c);
                } else if (iR == 26) {
                    if (this.d == null) {
                        this.d = new e();
                    }
                    c1336a.a(this.d);
                } else if (iR != 34) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.e == null) {
                        this.e = new j();
                    }
                    c1336a.a(this.e);
                }
            }
        }
    }

    public static final class d extends AbstractC1443e {
        public byte[][] b;

        public d() {
            d();
        }

        public d d() {
            this.b = C1497g.g;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            byte[][] bArr = this.b;
            if (bArr != null && bArr.length > 0) {
                int i = 0;
                while (true) {
                    byte[][] bArr2 = this.b;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        c1363b.b(1, bArr3);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            byte[][] bArr = this.b;
            if (bArr == null || bArr.length <= 0) {
                return iA;
            }
            int i = 0;
            int iA2 = 0;
            int i2 = 0;
            while (true) {
                byte[][] bArr2 = this.b;
                if (i >= bArr2.length) {
                    return iA + iA2 + (i2 * 1);
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i2++;
                    iA2 += C1363b.a(bArr3);
                }
                i++;
            }
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public d a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 10) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 10);
                    byte[][] bArr = this.b;
                    int length = bArr == null ? 0 : bArr.length;
                    int i = iA + length;
                    byte[][] bArr2 = new byte[i][];
                    if (length != 0) {
                        System.arraycopy(this.b, 0, bArr2, 0, length);
                    }
                    while (length < i - 1) {
                        bArr2[length] = c1336a.e();
                        c1336a.r();
                        length++;
                    }
                    bArr2[length] = c1336a.e();
                    this.b = bArr2;
                }
            }
        }
    }

    public static final class e extends AbstractC1443e {
        public long b;
        public int c;

        public e() {
            d();
        }

        public e d() {
            this.b = 0L;
            this.c = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            long j = this.b;
            if (j != 0) {
                c1363b.d(1, j);
            }
            int i = this.c;
            if (i != 0) {
                c1363b.d(2, i);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            long j = this.b;
            if (j != 0) {
                iA += C1363b.a(1, j);
            }
            int i = this.c;
            return i != 0 ? iA + C1363b.a(2, i) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public e a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.i();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.h();
                }
            }
        }
    }

    public static final class f extends AbstractC1443e {
        public byte[] b;
        public byte[] c;
        public i d;
        public g[] e;
        public int f;

        public f() {
            d();
        }

        public f d() {
            byte[] bArr = C1497g.h;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.e = g.e();
            this.f = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(2, this.c);
            }
            i iVar = this.d;
            if (iVar != null) {
                c1363b.b(3, iVar);
            }
            g[] gVarArr = this.e;
            if (gVarArr != null && gVarArr.length > 0) {
                int i = 0;
                while (true) {
                    g[] gVarArr2 = this.e;
                    if (i >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i];
                    if (gVar != null) {
                        c1363b.b(4, gVar);
                    }
                    i++;
                }
            }
            int i2 = this.f;
            if (i2 != 0) {
                c1363b.g(5, i2);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                iA += C1363b.a(2, this.c);
            }
            i iVar = this.d;
            if (iVar != null) {
                iA += C1363b.a(3, iVar);
            }
            g[] gVarArr = this.e;
            if (gVarArr != null && gVarArr.length > 0) {
                int i = 0;
                while (true) {
                    g[] gVarArr2 = this.e;
                    if (i >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i];
                    if (gVar != null) {
                        iA += C1363b.a(4, gVar);
                    }
                    i++;
                }
            }
            int i2 = this.f;
            return i2 != 0 ? iA + C1363b.c(5, i2) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public f a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR == 18) {
                    this.c = c1336a.e();
                } else if (iR == 26) {
                    if (this.d == null) {
                        this.d = new i();
                    }
                    c1336a.a(this.d);
                } else if (iR == 34) {
                    int iA = C1497g.a(c1336a, 34);
                    g[] gVarArr = this.e;
                    int length = gVarArr == null ? 0 : gVarArr.length;
                    int i = iA + length;
                    g[] gVarArr2 = new g[i];
                    if (length != 0) {
                        System.arraycopy(this.e, 0, gVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        gVarArr2[length] = new g();
                        c1336a.a(gVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    gVarArr2[length] = new g();
                    c1336a.a(gVarArr2[length]);
                    this.e = gVarArr2;
                } else if (iR != 40) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.f = c1336a.s();
                }
            }
        }
    }

    public static final class g extends AbstractC1443e {
        private static volatile g[] b;
        public int c;
        public c d;

        public g() {
            d();
        }

        public static g[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new g[0];
                    }
                }
            }
            return b;
        }

        public g d() {
            this.c = 0;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            int i = this.c;
            if (i != 0) {
                c1363b.g(1, i);
            }
            c cVar = this.d;
            if (cVar != null) {
                c1363b.b(2, cVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            int i = this.c;
            if (i != 0) {
                iA += C1363b.c(1, i);
            }
            c cVar = this.d;
            return cVar != null ? iA + C1363b.a(2, cVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public g a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.c = c1336a.s();
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new c();
                    }
                    c1336a.a(this.d);
                }
            }
        }
    }

    public static final class h extends AbstractC1443e {
        public f b;

        public h() {
            d();
        }

        public h d() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            f fVar = this.b;
            if (fVar != null) {
                c1363b.b(1, fVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            f fVar = this.b;
            return fVar != null ? iA + C1363b.a(1, fVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public h a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 10) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.b == null) {
                        this.b = new f();
                    }
                    c1336a.a(this.b);
                }
            }
        }
    }

    public static final class i extends AbstractC1443e {
        public a[] b;
        public int c;

        public static final class a extends AbstractC1443e {
            private static volatile a[] b;
            public byte[] c;
            public byte[] d;

            public a() {
                d();
            }

            public static a[] e() {
                if (b == null) {
                    synchronized (C1390c.a) {
                        if (b == null) {
                            b = new a[0];
                        }
                    }
                }
                return b;
            }

            public a d() {
                byte[] bArr = C1497g.h;
                this.c = bArr;
                this.d = bArr;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                if (!Arrays.equals(this.c, C1497g.h)) {
                    c1363b.b(1, this.c);
                }
                if (!Arrays.equals(this.d, C1497g.h)) {
                    c1363b.b(2, this.d);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a();
                if (!Arrays.equals(this.c, C1497g.h)) {
                    iA += C1363b.a(1, this.c);
                }
                return !Arrays.equals(this.d, C1497g.h) ? iA + C1363b.a(2, this.d) : iA;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 10) {
                        this.c = c1336a.e();
                    } else if (iR != 18) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        this.d = c1336a.e();
                    }
                }
            }
        }

        public i() {
            d();
        }

        public i d() {
            this.b = a.e();
            this.c = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            a[] aVarArr = this.b;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.b;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        c1363b.b(1, aVar);
                    }
                    i++;
                }
            }
            int i2 = this.c;
            if (i2 != 0) {
                c1363b.g(2, i2);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            a[] aVarArr = this.b;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.b;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        iA += C1363b.a(1, aVar);
                    }
                    i++;
                }
            }
            int i2 = this.c;
            return i2 != 0 ? iA + C1363b.c(2, i2) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public i a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    int iA = C1497g.a(c1336a, 10);
                    a[] aVarArr = this.b;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iA + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(this.b, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    this.b = aVarArr2;
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.s();
                }
            }
        }
    }

    public static final class j extends AbstractC1443e {
        public a b;
        public a[] c;

        public j() {
            d();
        }

        public j d() {
            this.b = null;
            this.c = a.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            a aVar = this.b;
            if (aVar != null) {
                c1363b.b(1, aVar);
            }
            a[] aVarArr = this.c;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.c;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar2 = aVarArr2[i];
                    if (aVar2 != null) {
                        c1363b.b(2, aVar2);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            a aVar = this.b;
            if (aVar != null) {
                iA += C1363b.a(1, aVar);
            }
            a[] aVarArr = this.c;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.c;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar2 = aVarArr2[i];
                    if (aVar2 != null) {
                        iA += C1363b.a(2, aVar2);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public j a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new a();
                    }
                    c1336a.a(this.b);
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 18);
                    a[] aVarArr = this.c;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iA + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(this.c, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    this.c = aVarArr2;
                }
            }
        }
    }

    public static final class k extends AbstractC1443e {
        public byte[] b;
        public byte[] c;
        public d d;
        public i e;
        public j f;
        public j g;
        public l[] h;

        public k() {
            d();
        }

        public k d() {
            byte[] bArr = C1497g.h;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = l.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(2, this.c);
            }
            d dVar = this.d;
            if (dVar != null) {
                c1363b.b(3, dVar);
            }
            i iVar = this.e;
            if (iVar != null) {
                c1363b.b(4, iVar);
            }
            j jVar = this.f;
            if (jVar != null) {
                c1363b.b(5, jVar);
            }
            j jVar2 = this.g;
            if (jVar2 != null) {
                c1363b.b(6, jVar2);
            }
            l[] lVarArr = this.h;
            if (lVarArr != null && lVarArr.length > 0) {
                int i = 0;
                while (true) {
                    l[] lVarArr2 = this.h;
                    if (i >= lVarArr2.length) {
                        break;
                    }
                    l lVar = lVarArr2[i];
                    if (lVar != null) {
                        c1363b.b(7, lVar);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                iA += C1363b.a(2, this.c);
            }
            d dVar = this.d;
            if (dVar != null) {
                iA += C1363b.a(3, dVar);
            }
            i iVar = this.e;
            if (iVar != null) {
                iA += C1363b.a(4, iVar);
            }
            j jVar = this.f;
            if (jVar != null) {
                iA += C1363b.a(5, jVar);
            }
            j jVar2 = this.g;
            if (jVar2 != null) {
                iA += C1363b.a(6, jVar2);
            }
            l[] lVarArr = this.h;
            if (lVarArr != null && lVarArr.length > 0) {
                int i = 0;
                while (true) {
                    l[] lVarArr2 = this.h;
                    if (i >= lVarArr2.length) {
                        break;
                    }
                    l lVar = lVarArr2[i];
                    if (lVar != null) {
                        iA += C1363b.a(7, lVar);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public k a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR == 18) {
                    this.c = c1336a.e();
                } else if (iR == 26) {
                    if (this.d == null) {
                        this.d = new d();
                    }
                    c1336a.a(this.d);
                } else if (iR == 34) {
                    if (this.e == null) {
                        this.e = new i();
                    }
                    c1336a.a(this.e);
                } else if (iR == 42) {
                    if (this.f == null) {
                        this.f = new j();
                    }
                    c1336a.a(this.f);
                } else if (iR == 50) {
                    if (this.g == null) {
                        this.g = new j();
                    }
                    c1336a.a(this.g);
                } else if (iR != 58) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 58);
                    l[] lVarArr = this.h;
                    int length = lVarArr == null ? 0 : lVarArr.length;
                    int i = iA + length;
                    l[] lVarArr2 = new l[i];
                    if (length != 0) {
                        System.arraycopy(this.h, 0, lVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        lVarArr2[length] = new l();
                        c1336a.a(lVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    lVarArr2[length] = new l();
                    c1336a.a(lVarArr2[length]);
                    this.h = lVarArr2;
                }
            }
        }
    }

    public static final class l extends AbstractC1443e {
        private static volatile l[] b;
        public byte[] c;

        public l() {
            d();
        }

        public static l[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new l[0];
                    }
                }
            }
            return b;
        }

        public l d() {
            this.c = C1497g.h;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(1, this.c);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            return !Arrays.equals(this.c, C1497g.h) ? iA + C1363b.a(1, this.c) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public l a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 10) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.e();
                }
            }
        }
    }

    public static final class m extends AbstractC1443e {
        public byte[] b;
        public byte[] c;
        public n d;

        public m() {
            d();
        }

        public m d() {
            byte[] bArr = C1497g.h;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                c1363b.b(2, this.c);
            }
            n nVar = this.d;
            if (nVar != null) {
                c1363b.b(3, nVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            if (!Arrays.equals(this.c, C1497g.h)) {
                iA += C1363b.a(2, this.c);
            }
            n nVar = this.d;
            return nVar != null ? iA + C1363b.a(3, nVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public m a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR == 18) {
                    this.c = c1336a.e();
                } else if (iR != 26) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new n();
                    }
                    c1336a.a(this.d);
                }
            }
        }
    }

    public static final class n extends AbstractC1443e {
        public byte[] b;
        public d c;
        public byte[] d;
        public i e;

        public n() {
            d();
        }

        public n d() {
            byte[] bArr = C1497g.h;
            this.b = bArr;
            this.c = null;
            this.d = bArr;
            this.e = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            if (!Arrays.equals(this.b, C1497g.h)) {
                c1363b.b(1, this.b);
            }
            d dVar = this.c;
            if (dVar != null) {
                c1363b.b(2, dVar);
            }
            if (!Arrays.equals(this.d, C1497g.h)) {
                c1363b.b(3, this.d);
            }
            i iVar = this.e;
            if (iVar != null) {
                c1363b.b(4, iVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            if (!Arrays.equals(this.b, C1497g.h)) {
                iA += C1363b.a(1, this.b);
            }
            d dVar = this.c;
            if (dVar != null) {
                iA += C1363b.a(2, dVar);
            }
            if (!Arrays.equals(this.d, C1497g.h)) {
                iA += C1363b.a(3, this.d);
            }
            i iVar = this.e;
            return iVar != null ? iA + C1363b.a(4, iVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public n a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.b = c1336a.e();
                } else if (iR == 18) {
                    if (this.c == null) {
                        this.c = new d();
                    }
                    c1336a.a(this.c);
                } else if (iR == 26) {
                    this.d = c1336a.e();
                } else if (iR != 34) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.e == null) {
                        this.e = new i();
                    }
                    c1336a.a(this.e);
                }
            }
        }
    }

    public static final class o extends AbstractC1443e {
        public k b;
        public n c;

        public o() {
            d();
        }

        public o d() {
            this.b = null;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            k kVar = this.b;
            if (kVar != null) {
                c1363b.b(1, kVar);
            }
            n nVar = this.c;
            if (nVar != null) {
                c1363b.b(2, nVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            k kVar = this.b;
            if (kVar != null) {
                iA += C1363b.a(1, kVar);
            }
            n nVar = this.c;
            return nVar != null ? iA + C1363b.a(2, nVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public o a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new k();
                    }
                    c1336a.a(this.b);
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new n();
                    }
                    c1336a.a(this.c);
                }
            }
        }
    }

    public static final class p extends AbstractC1443e {
        public k b;
        public m c;

        public p() {
            d();
        }

        public p d() {
            this.b = null;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            k kVar = this.b;
            if (kVar != null) {
                c1363b.b(1, kVar);
            }
            m mVar = this.c;
            if (mVar != null) {
                c1363b.b(2, mVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            k kVar = this.b;
            if (kVar != null) {
                iA += C1363b.a(1, kVar);
            }
            m mVar = this.c;
            return mVar != null ? iA + C1363b.a(2, mVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public p a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new k();
                    }
                    c1336a.a(this.b);
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new m();
                    }
                    c1336a.a(this.c);
                }
            }
        }
    }

    public static final class q extends AbstractC1443e {
        public n b;

        public q() {
            d();
        }

        public q d() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            n nVar = this.b;
            if (nVar != null) {
                c1363b.b(1, nVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            n nVar = this.b;
            return nVar != null ? iA + C1363b.a(1, nVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public q a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 10) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.b == null) {
                        this.b = new n();
                    }
                    c1336a.a(this.b);
                }
            }
        }
    }

    public Xp() {
        d();
    }

    public Xp d() {
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        int i2 = this.b;
        if (i2 != 0) {
            c1363b.d(1, i2);
        }
        q qVar = this.c;
        if (qVar != null) {
            c1363b.b(2, qVar);
        }
        o oVar = this.d;
        if (oVar != null) {
            c1363b.b(3, oVar);
        }
        p pVar = this.e;
        if (pVar != null) {
            c1363b.b(4, pVar);
        }
        b bVar = this.f;
        if (bVar != null) {
            c1363b.b(5, bVar);
        }
        h hVar = this.g;
        if (hVar != null) {
            c1363b.b(6, hVar);
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        int i2 = this.b;
        if (i2 != 0) {
            iA += C1363b.a(1, i2);
        }
        q qVar = this.c;
        if (qVar != null) {
            iA += C1363b.a(2, qVar);
        }
        o oVar = this.d;
        if (oVar != null) {
            iA += C1363b.a(3, oVar);
        }
        p pVar = this.e;
        if (pVar != null) {
            iA += C1363b.a(4, pVar);
        }
        b bVar = this.f;
        if (bVar != null) {
            iA += C1363b.a(5, bVar);
        }
        h hVar = this.g;
        return hVar != null ? iA + C1363b.a(6, hVar) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public Xp a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            if (iR == 0) {
                return this;
            }
            if (iR == 8) {
                int iH = c1336a.h();
                switch (iH) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.b = iH;
                        break;
                }
            } else if (iR == 18) {
                if (this.c == null) {
                    this.c = new q();
                }
                c1336a.a(this.c);
            } else if (iR == 26) {
                if (this.d == null) {
                    this.d = new o();
                }
                c1336a.a(this.d);
            } else if (iR == 34) {
                if (this.e == null) {
                    this.e = new p();
                }
                c1336a.a(this.e);
            } else if (iR == 42) {
                if (this.f == null) {
                    this.f = new b();
                }
                c1336a.a(this.f);
            } else if (iR != 50) {
                if (!C1497g.b(c1336a, iR)) {
                    return this;
                }
            } else {
                if (this.g == null) {
                    this.g = new h();
                }
                c1336a.a(this.g);
            }
        }
    }
}
