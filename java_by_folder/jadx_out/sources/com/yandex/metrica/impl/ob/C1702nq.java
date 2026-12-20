package com.yandex.metrica.impl.ob;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.constants.Constants;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1702nq extends AbstractC1443e {
    public String A;
    public String B;
    public String C;
    public String D;
    public long E;
    public long F;
    public boolean G;
    public i H;
    public f I;
    public a J;
    public int K;
    public int L;
    public q M;
    public p N;
    public p O;
    public p P;
    public String Q;
    public n R;
    public b S;
    public d T;
    public String[] U;
    public String b;
    public long c;
    public String[] d;
    public String e;
    public String f;
    public String[] g;
    public String[] h;
    public String[] i;
    public String[] j;
    public e k;
    public g[] l;
    public t m;
    public l n;
    public j[] o;
    public String p;
    public String q;
    public String r;
    public boolean s;
    public String t;
    public String u;
    public String[] v;
    public m w;
    public boolean x;
    public h[] y;
    public k z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a */
    public static final class a extends AbstractC1443e {
        public b b;
        public C0192a[] c;
        public long d;
        public long e;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a$a, reason: collision with other inner class name */
        public static final class C0192a extends AbstractC1443e {
            private static volatile C0192a[] b;
            public String c;
            public String d;
            public C0193a e;
            public b f;
            public c g;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a$a$a, reason: collision with other inner class name */
            public static final class C0193a extends AbstractC1443e {
                public int b;
                public byte[] c;
                public byte[] d;

                public C0193a() {
                    d();
                }

                public C0193a d() {
                    this.b = 0;
                    byte[] bArr = C1497g.h;
                    this.c = bArr;
                    this.d = bArr;
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.d(1, this.b);
                    if (!Arrays.equals(this.c, C1497g.h)) {
                        c1363b.b(2, this.c);
                    }
                    if (!Arrays.equals(this.d, C1497g.h)) {
                        c1363b.b(3, this.d);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b);
                    if (!Arrays.equals(this.c, C1497g.h)) {
                        iA += C1363b.a(2, this.c);
                    }
                    return !Arrays.equals(this.d, C1497g.h) ? iA + C1363b.a(3, this.d) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public C0193a a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 8) {
                            this.b = c1336a.h();
                        } else if (iR == 18) {
                            this.c = c1336a.e();
                        } else if (iR != 26) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            this.d = c1336a.e();
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a$a$b */
            public static final class b extends AbstractC1443e {
                public String b;
                public byte[] c;
                public byte[] d;

                public b() {
                    d();
                }

                public b d() {
                    this.b = "";
                    byte[] bArr = C1497g.h;
                    this.c = bArr;
                    this.d = bArr;
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.b(1, this.b);
                    if (!Arrays.equals(this.c, C1497g.h)) {
                        c1363b.b(2, this.c);
                    }
                    if (!Arrays.equals(this.d, C1497g.h)) {
                        c1363b.b(3, this.d);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b);
                    if (!Arrays.equals(this.c, C1497g.h)) {
                        iA += C1363b.a(2, this.c);
                    }
                    return !Arrays.equals(this.d, C1497g.h) ? iA + C1363b.a(3, this.d) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public b a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 10) {
                            this.b = c1336a.q();
                        } else if (iR == 18) {
                            this.c = c1336a.e();
                        } else if (iR != 26) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            this.d = c1336a.e();
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a$a$c */
            public static final class c extends AbstractC1443e {
                public String b;
                public String c;

                public c() {
                    d();
                }

                public c d() {
                    this.b = "";
                    this.c = "";
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.b(1, this.b);
                    if (!this.c.equals("")) {
                        c1363b.b(2, this.c);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b);
                    return !this.c.equals("") ? iA + C1363b.a(2, this.c) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public c a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 10) {
                            this.b = c1336a.q();
                        } else if (iR != 18) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            this.c = c1336a.q();
                        }
                    }
                }
            }

            public C0192a() {
                d();
            }

            public static C0192a[] e() {
                if (b == null) {
                    synchronized (C1390c.a) {
                        if (b == null) {
                            b = new C0192a[0];
                        }
                    }
                }
                return b;
            }

            public C0192a d() {
                this.c = "";
                this.d = "";
                this.e = null;
                this.f = null;
                this.g = null;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                if (!this.c.equals("")) {
                    c1363b.b(1, this.c);
                }
                if (!this.d.equals("")) {
                    c1363b.b(2, this.d);
                }
                C0193a c0193a = this.e;
                if (c0193a != null) {
                    c1363b.b(3, c0193a);
                }
                b bVar = this.f;
                if (bVar != null) {
                    c1363b.b(4, bVar);
                }
                c cVar = this.g;
                if (cVar != null) {
                    c1363b.b(5, cVar);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a();
                if (!this.c.equals("")) {
                    iA += C1363b.a(1, this.c);
                }
                if (!this.d.equals("")) {
                    iA += C1363b.a(2, this.d);
                }
                C0193a c0193a = this.e;
                if (c0193a != null) {
                    iA += C1363b.a(3, c0193a);
                }
                b bVar = this.f;
                if (bVar != null) {
                    iA += C1363b.a(4, bVar);
                }
                c cVar = this.g;
                return cVar != null ? iA + C1363b.a(5, cVar) : iA;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public C0192a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 10) {
                        this.c = c1336a.q();
                    } else if (iR == 18) {
                        this.d = c1336a.q();
                    } else if (iR == 26) {
                        if (this.e == null) {
                            this.e = new C0193a();
                        }
                        c1336a.a(this.e);
                    } else if (iR == 34) {
                        if (this.f == null) {
                            this.f = new b();
                        }
                        c1336a.a(this.f);
                    } else if (iR != 42) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        if (this.g == null) {
                            this.g = new c();
                        }
                        c1336a.a(this.g);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$a$b */
        public static final class b extends AbstractC1443e {
            public int b;
            public int c;
            public int d;
            public int e;
            public long f;

            public b() {
                d();
            }

            public b d() {
                this.b = 1;
                this.c = 2;
                this.d = 3;
                this.e = 1;
                this.f = 300000L;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                int i = this.b;
                if (i != 1) {
                    c1363b.d(1, i);
                }
                int i2 = this.c;
                if (i2 != 2) {
                    c1363b.d(2, i2);
                }
                int i3 = this.d;
                if (i3 != 3) {
                    c1363b.d(3, i3);
                }
                int i4 = this.e;
                if (i4 != 1) {
                    c1363b.d(4, i4);
                }
                long j = this.f;
                if (j != 300000) {
                    c1363b.d(5, j);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a();
                int i = this.b;
                if (i != 1) {
                    iA += C1363b.a(1, i);
                }
                int i2 = this.c;
                if (i2 != 2) {
                    iA += C1363b.a(2, i2);
                }
                int i3 = this.d;
                if (i3 != 3) {
                    iA += C1363b.a(3, i3);
                }
                int i4 = this.e;
                if (i4 != 1) {
                    iA += C1363b.a(4, i4);
                }
                long j = this.f;
                return j != 300000 ? iA + C1363b.a(5, j) : iA;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public b a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 8) {
                        int iH = c1336a.h();
                        if (iH == 1 || iH == 2 || iH == 3) {
                            this.b = iH;
                        }
                    } else if (iR == 16) {
                        int iH2 = c1336a.h();
                        if (iH2 == 1 || iH2 == 2) {
                            this.c = iH2;
                        }
                    } else if (iR == 24) {
                        int iH3 = c1336a.h();
                        if (iH3 == 1 || iH3 == 2 || iH3 == 3) {
                            this.d = iH3;
                        }
                    } else if (iR == 32) {
                        int iH4 = c1336a.h();
                        if (iH4 == 1 || iH4 == 2 || iH4 == 3) {
                            this.e = iH4;
                        }
                    } else if (iR != 40) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        this.f = c1336a.i();
                    }
                }
            }
        }

        public a() {
            d();
        }

        public a d() {
            this.b = null;
            this.c = C0192a.e();
            this.d = 1200000L;
            this.e = 259200000L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            b bVar = this.b;
            if (bVar != null) {
                c1363b.b(1, bVar);
            }
            C0192a[] c0192aArr = this.c;
            if (c0192aArr != null && c0192aArr.length > 0) {
                int i = 0;
                while (true) {
                    C0192a[] c0192aArr2 = this.c;
                    if (i >= c0192aArr2.length) {
                        break;
                    }
                    C0192a c0192a = c0192aArr2[i];
                    if (c0192a != null) {
                        c1363b.b(2, c0192a);
                    }
                    i++;
                }
            }
            c1363b.d(3, this.d);
            c1363b.d(4, this.e);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            b bVar = this.b;
            if (bVar != null) {
                iA += C1363b.a(1, bVar);
            }
            C0192a[] c0192aArr = this.c;
            if (c0192aArr != null && c0192aArr.length > 0) {
                int i = 0;
                while (true) {
                    C0192a[] c0192aArr2 = this.c;
                    if (i >= c0192aArr2.length) {
                        break;
                    }
                    C0192a c0192a = c0192aArr2[i];
                    if (c0192a != null) {
                        iA += C1363b.a(2, c0192a);
                    }
                    i++;
                }
            }
            return iA + C1363b.a(3, this.d) + C1363b.a(4, this.e);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public a a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new b();
                    }
                    c1336a.a(this.b);
                } else if (iR == 18) {
                    int iA = C1497g.a(c1336a, 18);
                    C0192a[] c0192aArr = this.c;
                    int length = c0192aArr == null ? 0 : c0192aArr.length;
                    int i = iA + length;
                    C0192a[] c0192aArr2 = new C0192a[i];
                    if (length != 0) {
                        System.arraycopy(this.c, 0, c0192aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c0192aArr2[length] = new C0192a();
                        c1336a.a(c0192aArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    c0192aArr2[length] = new C0192a();
                    c1336a.a(c0192aArr2[length]);
                    this.c = c0192aArr2;
                } else if (iR == 24) {
                    this.d = c1336a.i();
                } else if (iR != 32) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.e = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$b */
    public static final class b extends AbstractC1443e {
        public long b;
        public long c;
        public long d;
        public long e;

        public b() {
            d();
        }

        public b d() {
            this.b = 10000L;
            this.c = 10000L;
            this.d = 10000L;
            this.e = 10000L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            long j = this.b;
            if (j != 10000) {
                c1363b.d(1, j);
            }
            long j2 = this.c;
            if (j2 != 10000) {
                c1363b.d(2, j2);
            }
            long j3 = this.d;
            if (j3 != 10000) {
                c1363b.d(3, j3);
            }
            long j4 = this.e;
            if (j4 != 10000) {
                c1363b.d(4, j4);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            long j = this.b;
            if (j != 10000) {
                iA += C1363b.a(1, j);
            }
            long j2 = this.c;
            if (j2 != 10000) {
                iA += C1363b.a(2, j2);
            }
            long j3 = this.d;
            if (j3 != 10000) {
                iA += C1363b.a(3, j3);
            }
            long j4 = this.e;
            return j4 != 10000 ? iA + C1363b.a(4, j4) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public b a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.i();
                } else if (iR == 16) {
                    this.c = c1336a.i();
                } else if (iR == 24) {
                    this.d = c1336a.i();
                } else if (iR != 32) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.e = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$c */
    public static final class c extends AbstractC1443e {
        public long b;
        public int c;

        public c() {
            d();
        }

        public c d() {
            this.b = 0L;
            this.c = 86400;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            int i = this.c;
            if (i != 86400) {
                c1363b.d(2, i);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b);
            int i = this.c;
            return i != 86400 ? iA + C1363b.a(2, i) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public c a(C1336a c1336a) throws IOException {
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$d */
    public static final class d extends AbstractC1443e {
        public c b;
        public c c;
        public c d;

        public d() {
            d();
        }

        public d d() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c cVar = this.b;
            if (cVar != null) {
                c1363b.b(1, cVar);
            }
            c cVar2 = this.c;
            if (cVar2 != null) {
                c1363b.b(2, cVar2);
            }
            c cVar3 = this.d;
            if (cVar3 != null) {
                c1363b.b(3, cVar3);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            c cVar = this.b;
            if (cVar != null) {
                iA += C1363b.a(1, cVar);
            }
            c cVar2 = this.c;
            if (cVar2 != null) {
                iA += C1363b.a(2, cVar2);
            }
            c cVar3 = this.d;
            return cVar3 != null ? iA + C1363b.a(3, cVar3) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public d a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new c();
                    }
                    c1336a.a(this.b);
                } else if (iR == 18) {
                    if (this.c == null) {
                        this.c = new c();
                    }
                    c1336a.a(this.c);
                } else if (iR != 26) {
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$e */
    public static final class e extends AbstractC1443e {
        public boolean A;
        public boolean B;
        public boolean C;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q;
        public boolean r;
        public boolean s;
        public boolean t;
        public boolean u;
        public boolean v;
        public boolean w;
        public boolean x;
        public boolean y;
        public boolean z;

        public e() {
            d();
        }

        public e d() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = true;
            this.q = false;
            this.r = false;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
            this.A = true;
            this.B = false;
            this.C = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.b);
            c1363b.b(2, this.c);
            c1363b.b(3, this.d);
            c1363b.b(4, this.e);
            c1363b.b(5, this.f);
            c1363b.b(6, this.g);
            c1363b.b(8, this.h);
            c1363b.b(9, this.i);
            c1363b.b(10, this.j);
            c1363b.b(11, this.k);
            c1363b.b(12, this.l);
            c1363b.b(13, this.m);
            c1363b.b(14, this.n);
            c1363b.b(15, this.o);
            c1363b.b(16, this.p);
            c1363b.b(17, this.q);
            c1363b.b(18, this.r);
            c1363b.b(19, this.s);
            c1363b.b(20, this.t);
            c1363b.b(21, this.u);
            c1363b.b(22, this.v);
            c1363b.b(23, this.w);
            c1363b.b(24, this.x);
            c1363b.b(25, this.y);
            c1363b.b(26, this.z);
            c1363b.b(27, this.A);
            c1363b.b(28, this.B);
            boolean z = this.C;
            if (z) {
                c1363b.b(29, z);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c) + C1363b.a(3, this.d) + C1363b.a(4, this.e) + C1363b.a(5, this.f) + C1363b.a(6, this.g) + C1363b.a(8, this.h) + C1363b.a(9, this.i) + C1363b.a(10, this.j) + C1363b.a(11, this.k) + C1363b.a(12, this.l) + C1363b.a(13, this.m) + C1363b.a(14, this.n) + C1363b.a(15, this.o) + C1363b.a(16, this.p) + C1363b.a(17, this.q) + C1363b.a(18, this.r) + C1363b.a(19, this.s) + C1363b.a(20, this.t) + C1363b.a(21, this.u) + C1363b.a(22, this.v) + C1363b.a(23, this.w) + C1363b.a(24, this.x) + C1363b.a(25, this.y) + C1363b.a(26, this.z) + C1363b.a(27, this.A) + C1363b.a(28, this.B);
            boolean z = this.C;
            return z ? iA + C1363b.a(29, z) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public e a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                switch (iR) {
                    case 0:
                        return this;
                    case 8:
                        this.b = c1336a.d();
                        break;
                    case 16:
                        this.c = c1336a.d();
                        break;
                    case 24:
                        this.d = c1336a.d();
                        break;
                    case 32:
                        this.e = c1336a.d();
                        break;
                    case 40:
                        this.f = c1336a.d();
                        break;
                    case 48:
                        this.g = c1336a.d();
                        break;
                    case 64:
                        this.h = c1336a.d();
                        break;
                    case 72:
                        this.i = c1336a.d();
                        break;
                    case 80:
                        this.j = c1336a.d();
                        break;
                    case 88:
                        this.k = c1336a.d();
                        break;
                    case 96:
                        this.l = c1336a.d();
                        break;
                    case 104:
                        this.m = c1336a.d();
                        break;
                    case 112:
                        this.n = c1336a.d();
                        break;
                    case 120:
                        this.o = c1336a.d();
                        break;
                    case 128:
                        this.p = c1336a.d();
                        break;
                    case 136:
                        this.q = c1336a.d();
                        break;
                    case 144:
                        this.r = c1336a.d();
                        break;
                    case 152:
                        this.s = c1336a.d();
                        break;
                    case 160:
                        this.t = c1336a.d();
                        break;
                    case 168:
                        this.u = c1336a.d();
                        break;
                    case 176:
                        this.v = c1336a.d();
                        break;
                    case 184:
                        this.w = c1336a.d();
                        break;
                    case PsExtractor.AUDIO_STREAM /* 192 */:
                        this.x = c1336a.d();
                        break;
                    case 200:
                        this.y = c1336a.d();
                        break;
                    case 208:
                        this.z = c1336a.d();
                        break;
                    case 216:
                        this.A = c1336a.d();
                        break;
                    case 224:
                        this.B = c1336a.d();
                        break;
                    case 232:
                        this.C = c1336a.d();
                        break;
                    default:
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$f */
    public static final class f extends AbstractC1443e {
        public long b;

        public f() {
            d();
        }

        public f d() {
            this.b = 900L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public f a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 8) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.b = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g */
    public static final class g extends AbstractC1443e {
        private static volatile g[] b;
        public a c;
        public b d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$a */
        public static final class a extends AbstractC1443e {
            public long b;
            public float c;
            public int d;
            public int e;
            public long f;
            public int g;
            public boolean h;
            public boolean i;
            public boolean j;
            public long k;
            public C0194a l;
            public C0194a m;
            public C0194a n;
            public C0194a o;
            public b p;
            public boolean q;
            public boolean r;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$a$a, reason: collision with other inner class name */
            public static final class C0194a extends AbstractC1443e {
                public boolean b;
                public boolean c;
                public C0195a d;

                /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$a$a$a, reason: collision with other inner class name */
                public static final class C0195a extends AbstractC1443e {
                    public long b;
                    public long c;

                    public C0195a() {
                        d();
                    }

                    public C0195a d() {
                        this.b = 0L;
                        this.c = 0L;
                        this.a = -1;
                        return this;
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public void a(C1363b c1363b) throws IOException {
                        c1363b.d(1, this.b);
                        c1363b.d(2, this.c);
                        super.a(c1363b);
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    protected int a() {
                        return super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public C0195a a(C1336a c1336a) throws IOException {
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
                                this.c = c1336a.i();
                            }
                        }
                    }
                }

                public C0194a() {
                    d();
                }

                public C0194a d() {
                    this.b = true;
                    this.c = false;
                    this.d = null;
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.b(1, this.b);
                    c1363b.b(2, this.c);
                    C0195a c0195a = this.d;
                    if (c0195a != null) {
                        c1363b.b(3, c0195a);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
                    C0195a c0195a = this.d;
                    return c0195a != null ? iA + C1363b.a(3, c0195a) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public C0194a a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 8) {
                            this.b = c1336a.d();
                        } else if (iR == 16) {
                            this.c = c1336a.d();
                        } else if (iR != 26) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            if (this.d == null) {
                                this.d = new C0195a();
                            }
                            c1336a.a(this.d);
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$a$b */
            public static final class b extends AbstractC1443e {
                public boolean b;
                public boolean c;
                public C0196a d;

                /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$a$b$a, reason: collision with other inner class name */
                public static final class C0196a extends AbstractC1443e {
                    public long b;
                    public long c;
                    public int d;

                    public C0196a() {
                        d();
                    }

                    public C0196a d() {
                        this.b = 0L;
                        this.c = 0L;
                        this.d = 0;
                        this.a = -1;
                        return this;
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public void a(C1363b c1363b) throws IOException {
                        c1363b.d(1, this.b);
                        c1363b.d(2, this.c);
                        c1363b.d(3, this.d);
                        super.a(c1363b);
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    protected int a() {
                        return super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c) + C1363b.a(3, this.d);
                    }

                    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                    public C0196a a(C1336a c1336a) throws IOException {
                        while (true) {
                            int iR = c1336a.r();
                            if (iR == 0) {
                                return this;
                            }
                            if (iR == 8) {
                                this.b = c1336a.i();
                            } else if (iR == 16) {
                                this.c = c1336a.i();
                            } else if (iR != 24) {
                                if (!C1497g.b(c1336a, iR)) {
                                    return this;
                                }
                            } else {
                                int iH = c1336a.h();
                                if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                                    this.d = iH;
                                }
                            }
                        }
                    }
                }

                public b() {
                    d();
                }

                public b d() {
                    this.b = true;
                    this.c = false;
                    this.d = null;
                    this.a = -1;
                    return this;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public void a(C1363b c1363b) throws IOException {
                    c1363b.b(1, this.b);
                    c1363b.b(2, this.c);
                    C0196a c0196a = this.d;
                    if (c0196a != null) {
                        c1363b.b(3, c0196a);
                    }
                    super.a(c1363b);
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                protected int a() {
                    int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
                    C0196a c0196a = this.d;
                    return c0196a != null ? iA + C1363b.a(3, c0196a) : iA;
                }

                @Override // com.yandex.metrica.impl.ob.AbstractC1443e
                public b a(C1336a c1336a) throws IOException {
                    while (true) {
                        int iR = c1336a.r();
                        if (iR == 0) {
                            return this;
                        }
                        if (iR == 8) {
                            this.b = c1336a.d();
                        } else if (iR == 16) {
                            this.c = c1336a.d();
                        } else if (iR != 26) {
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                        } else {
                            if (this.d == null) {
                                this.d = new C0196a();
                            }
                            c1336a.a(this.d);
                        }
                    }
                }
            }

            public a() {
                d();
            }

            public a d() {
                this.b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                this.c = 10.0f;
                this.d = 20;
                this.e = 200;
                this.f = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
                this.g = 10000;
                this.h = false;
                this.i = false;
                this.j = true;
                this.k = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
                this.l = null;
                this.m = null;
                this.n = null;
                this.o = null;
                this.p = null;
                this.q = false;
                this.r = false;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.d(1, this.b);
                c1363b.b(2, this.c);
                c1363b.d(3, this.d);
                c1363b.d(4, this.e);
                c1363b.d(5, this.f);
                c1363b.d(6, this.g);
                c1363b.b(7, this.h);
                c1363b.b(8, this.i);
                c1363b.d(9, this.k);
                C0194a c0194a = this.l;
                if (c0194a != null) {
                    c1363b.b(10, c0194a);
                }
                C0194a c0194a2 = this.m;
                if (c0194a2 != null) {
                    c1363b.b(11, c0194a2);
                }
                C0194a c0194a3 = this.n;
                if (c0194a3 != null) {
                    c1363b.b(12, c0194a3);
                }
                c1363b.b(13, this.j);
                C0194a c0194a4 = this.o;
                if (c0194a4 != null) {
                    c1363b.b(14, c0194a4);
                }
                b bVar = this.p;
                if (bVar != null) {
                    c1363b.b(15, bVar);
                }
                boolean z = this.q;
                if (z) {
                    c1363b.b(16, z);
                }
                boolean z2 = this.r;
                if (z2) {
                    c1363b.b(17, z2);
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c) + C1363b.a(3, this.d) + C1363b.a(4, this.e) + C1363b.a(5, this.f) + C1363b.a(6, this.g) + C1363b.a(7, this.h) + C1363b.a(8, this.i) + C1363b.a(9, this.k);
                C0194a c0194a = this.l;
                if (c0194a != null) {
                    iA += C1363b.a(10, c0194a);
                }
                C0194a c0194a2 = this.m;
                if (c0194a2 != null) {
                    iA += C1363b.a(11, c0194a2);
                }
                C0194a c0194a3 = this.n;
                if (c0194a3 != null) {
                    iA += C1363b.a(12, c0194a3);
                }
                int iA2 = iA + C1363b.a(13, this.j);
                C0194a c0194a4 = this.o;
                if (c0194a4 != null) {
                    iA2 += C1363b.a(14, c0194a4);
                }
                b bVar = this.p;
                if (bVar != null) {
                    iA2 += C1363b.a(15, bVar);
                }
                boolean z = this.q;
                if (z) {
                    iA2 += C1363b.a(16, z);
                }
                boolean z2 = this.r;
                return z2 ? iA2 + C1363b.a(17, z2) : iA2;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    switch (iR) {
                        case 0:
                            return this;
                        case 8:
                            this.b = c1336a.i();
                            break;
                        case 21:
                            this.c = c1336a.g();
                            break;
                        case 24:
                            this.d = c1336a.h();
                            break;
                        case 32:
                            this.e = c1336a.h();
                            break;
                        case 40:
                            this.f = c1336a.i();
                            break;
                        case 48:
                            this.g = c1336a.h();
                            break;
                        case 56:
                            this.h = c1336a.d();
                            break;
                        case 64:
                            this.i = c1336a.d();
                            break;
                        case 72:
                            this.k = c1336a.i();
                            break;
                        case 82:
                            if (this.l == null) {
                                this.l = new C0194a();
                            }
                            c1336a.a(this.l);
                            break;
                        case 90:
                            if (this.m == null) {
                                this.m = new C0194a();
                            }
                            c1336a.a(this.m);
                            break;
                        case 98:
                            if (this.n == null) {
                                this.n = new C0194a();
                            }
                            c1336a.a(this.n);
                            break;
                        case 104:
                            this.j = c1336a.d();
                            break;
                        case 114:
                            if (this.o == null) {
                                this.o = new C0194a();
                            }
                            c1336a.a(this.o);
                            break;
                        case 122:
                            if (this.p == null) {
                                this.p = new b();
                            }
                            c1336a.a(this.p);
                            break;
                        case 128:
                            this.q = c1336a.d();
                            break;
                        case 136:
                            this.r = c1336a.d();
                            break;
                        default:
                            if (!C1497g.b(c1336a, iR)) {
                                return this;
                            }
                            break;
                            break;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$g$b */
        public static final class b extends AbstractC1443e {
            public int[] b;
            public int[] c;

            public b() {
                d();
            }

            public b d() {
                int[] iArr = C1497g.a;
                this.b = iArr;
                this.c = iArr;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                int[] iArr = this.b;
                int i = 0;
                if (iArr != null && iArr.length > 0) {
                    int i2 = 0;
                    while (true) {
                        int[] iArr2 = this.b;
                        if (i2 >= iArr2.length) {
                            break;
                        }
                        c1363b.d(1, iArr2[i2]);
                        i2++;
                    }
                }
                int[] iArr3 = this.c;
                if (iArr3 != null && iArr3.length > 0) {
                    while (true) {
                        int[] iArr4 = this.c;
                        if (i >= iArr4.length) {
                            break;
                        }
                        c1363b.d(2, iArr4[i]);
                        i++;
                    }
                }
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                int[] iArr;
                int iA = super.a();
                int[] iArr2 = this.b;
                int i = 0;
                if (iArr2 != null && iArr2.length > 0) {
                    int i2 = 0;
                    int iA2 = 0;
                    while (true) {
                        iArr = this.b;
                        if (i2 >= iArr.length) {
                            break;
                        }
                        iA2 += C1363b.a(iArr[i2]);
                        i2++;
                    }
                    iA = iA + iA2 + (iArr.length * 1);
                }
                int[] iArr3 = this.c;
                if (iArr3 == null || iArr3.length <= 0) {
                    return iA;
                }
                int iA3 = 0;
                while (true) {
                    int[] iArr4 = this.c;
                    if (i < iArr4.length) {
                        iA3 += C1363b.a(iArr4[i]);
                        i++;
                    } else {
                        return iA + iA3 + (iArr4.length * 1);
                    }
                }
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public b a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 8) {
                        int iA = C1497g.a(c1336a, 8);
                        int[] iArr = new int[iA];
                        int i = 0;
                        for (int i2 = 0; i2 < iA; i2++) {
                            if (i2 != 0) {
                                c1336a.r();
                            }
                            int iH = c1336a.h();
                            if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                                iArr[i] = iH;
                                i++;
                            }
                        }
                        if (i != 0) {
                            int[] iArr2 = this.b;
                            int length = iArr2 == null ? 0 : iArr2.length;
                            if (length == 0 && i == iA) {
                                this.b = iArr;
                            } else {
                                int[] iArr3 = new int[length + i];
                                if (length != 0) {
                                    System.arraycopy(this.b, 0, iArr3, 0, length);
                                }
                                System.arraycopy(iArr, 0, iArr3, length, i);
                                this.b = iArr3;
                            }
                        }
                    } else if (iR == 10) {
                        int iD = c1336a.d(c1336a.m());
                        int iB = c1336a.b();
                        int i3 = 0;
                        while (c1336a.a() > 0) {
                            int iH2 = c1336a.h();
                            if (iH2 == 0 || iH2 == 1 || iH2 == 2 || iH2 == 3 || iH2 == 4) {
                                i3++;
                            }
                        }
                        if (i3 != 0) {
                            c1336a.f(iB);
                            int[] iArr4 = this.b;
                            int length2 = iArr4 == null ? 0 : iArr4.length;
                            int[] iArr5 = new int[i3 + length2];
                            if (length2 != 0) {
                                System.arraycopy(this.b, 0, iArr5, 0, length2);
                            }
                            while (c1336a.a() > 0) {
                                int iH3 = c1336a.h();
                                if (iH3 == 0 || iH3 == 1 || iH3 == 2 || iH3 == 3 || iH3 == 4) {
                                    iArr5[length2] = iH3;
                                    length2++;
                                }
                            }
                            this.b = iArr5;
                        }
                        c1336a.c(iD);
                    } else if (iR == 16) {
                        int iA2 = C1497g.a(c1336a, 16);
                        int[] iArr6 = new int[iA2];
                        int i4 = 0;
                        for (int i5 = 0; i5 < iA2; i5++) {
                            if (i5 != 0) {
                                c1336a.r();
                            }
                            int iH4 = c1336a.h();
                            if (iH4 == 0 || iH4 == 1 || iH4 == 2 || iH4 == 3) {
                                iArr6[i4] = iH4;
                                i4++;
                            }
                        }
                        if (i4 != 0) {
                            int[] iArr7 = this.c;
                            int length3 = iArr7 == null ? 0 : iArr7.length;
                            if (length3 == 0 && i4 == iA2) {
                                this.c = iArr6;
                            } else {
                                int[] iArr8 = new int[length3 + i4];
                                if (length3 != 0) {
                                    System.arraycopy(this.c, 0, iArr8, 0, length3);
                                }
                                System.arraycopy(iArr6, 0, iArr8, length3, i4);
                                this.c = iArr8;
                            }
                        }
                    } else if (iR != 18) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        int iD2 = c1336a.d(c1336a.m());
                        int iB2 = c1336a.b();
                        int i6 = 0;
                        while (c1336a.a() > 0) {
                            int iH5 = c1336a.h();
                            if (iH5 == 0 || iH5 == 1 || iH5 == 2 || iH5 == 3) {
                                i6++;
                            }
                        }
                        if (i6 != 0) {
                            c1336a.f(iB2);
                            int[] iArr9 = this.c;
                            int length4 = iArr9 == null ? 0 : iArr9.length;
                            int[] iArr10 = new int[i6 + length4];
                            if (length4 != 0) {
                                System.arraycopy(this.c, 0, iArr10, 0, length4);
                            }
                            while (c1336a.a() > 0) {
                                int iH6 = c1336a.h();
                                if (iH6 == 0 || iH6 == 1 || iH6 == 2 || iH6 == 3) {
                                    iArr10[length4] = iH6;
                                    length4++;
                                }
                            }
                            this.c = iArr10;
                        }
                        c1336a.c(iD2);
                    }
                }
            }
        }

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
            this.c = null;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            a aVar = this.c;
            if (aVar != null) {
                c1363b.b(1, aVar);
            }
            b bVar = this.d;
            if (bVar != null) {
                c1363b.b(2, bVar);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            a aVar = this.c;
            if (aVar != null) {
                iA += C1363b.a(1, aVar);
            }
            b bVar = this.d;
            return bVar != null ? iA + C1363b.a(2, bVar) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public g a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.c == null) {
                        this.c = new a();
                    }
                    c1336a.a(this.c);
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new b();
                    }
                    c1336a.a(this.d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$h */
    public static final class h extends AbstractC1443e {
        private static volatile h[] b;
        public String c;
        public boolean d;

        public h() {
            d();
        }

        public static h[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new h[0];
                    }
                }
            }
            return b;
        }

        public h d() {
            this.c = "";
            this.d = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.c);
            c1363b.b(2, this.d);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public h a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.q();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.d = c1336a.d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$i */
    public static final class i extends AbstractC1443e {
        public long b;
        public long c;

        public i() {
            d();
        }

        public i d() {
            this.b = 86400L;
            this.c = 432000L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            c1363b.d(2, this.c);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public i a(C1336a c1336a) throws IOException {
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
                    this.c = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$j */
    public static final class j extends AbstractC1443e {
        private static volatile j[] b;
        public String c;
        public String d;
        public String e;
        public a[] f;
        public long g;
        public int[] h;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$j$a */
        public static final class a extends AbstractC1443e {
            private static volatile a[] b;
            public String c;
            public String d;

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
                this.c = "";
                this.d = "";
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.b(1, this.c);
                c1363b.b(2, this.d);
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                return super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 10) {
                        this.c = c1336a.q();
                    } else if (iR != 18) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        this.d = c1336a.q();
                    }
                }
            }
        }

        public j() {
            d();
        }

        public static j[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new j[0];
                    }
                }
            }
            return b;
        }

        public j d() {
            this.c = "";
            this.d = "";
            this.e = "";
            this.f = a.e();
            this.g = 0L;
            this.h = C1497g.a;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.c);
            c1363b.b(2, this.d);
            c1363b.b(3, this.e);
            a[] aVarArr = this.f;
            int i = 0;
            if (aVarArr != null && aVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    a[] aVarArr2 = this.f;
                    if (i2 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i2];
                    if (aVar != null) {
                        c1363b.b(4, aVar);
                    }
                    i2++;
                }
            }
            c1363b.d(5, this.g);
            int[] iArr = this.h;
            if (iArr != null && iArr.length > 0) {
                while (true) {
                    int[] iArr2 = this.h;
                    if (i >= iArr2.length) {
                        break;
                    }
                    c1363b.d(6, iArr2[i]);
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d) + C1363b.a(3, this.e);
            a[] aVarArr = this.f;
            int i = 0;
            if (aVarArr != null && aVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    a[] aVarArr2 = this.f;
                    if (i2 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i2];
                    if (aVar != null) {
                        iA += C1363b.a(4, aVar);
                    }
                    i2++;
                }
            }
            int iA2 = iA + C1363b.a(5, this.g);
            int[] iArr = this.h;
            if (iArr == null || iArr.length <= 0) {
                return iA2;
            }
            int iA3 = 0;
            while (true) {
                int[] iArr2 = this.h;
                if (i < iArr2.length) {
                    iA3 += C1363b.a(iArr2[i]);
                    i++;
                } else {
                    return iA2 + iA3 + (iArr2.length * 1);
                }
            }
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public j a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    this.c = c1336a.q();
                } else if (iR == 18) {
                    this.d = c1336a.q();
                } else if (iR == 26) {
                    this.e = c1336a.q();
                } else if (iR == 34) {
                    int iA = C1497g.a(c1336a, 34);
                    a[] aVarArr = this.f;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iA + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(this.f, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    this.f = aVarArr2;
                } else if (iR == 40) {
                    this.g = c1336a.i();
                } else if (iR == 48) {
                    int iA2 = C1497g.a(c1336a, 48);
                    int[] iArr = new int[iA2];
                    int i2 = 0;
                    for (int i3 = 0; i3 < iA2; i3++) {
                        if (i3 != 0) {
                            c1336a.r();
                        }
                        int iH = c1336a.h();
                        if (iH == 1 || iH == 2) {
                            iArr[i2] = iH;
                            i2++;
                        }
                    }
                    if (i2 != 0) {
                        int[] iArr2 = this.h;
                        int length2 = iArr2 == null ? 0 : iArr2.length;
                        if (length2 == 0 && i2 == iA2) {
                            this.h = iArr;
                        } else {
                            int[] iArr3 = new int[length2 + i2];
                            if (length2 != 0) {
                                System.arraycopy(this.h, 0, iArr3, 0, length2);
                            }
                            System.arraycopy(iArr, 0, iArr3, length2, i2);
                            this.h = iArr3;
                        }
                    }
                } else if (iR != 50) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iD = c1336a.d(c1336a.m());
                    int iB = c1336a.b();
                    int i4 = 0;
                    while (c1336a.a() > 0) {
                        int iH2 = c1336a.h();
                        if (iH2 == 1 || iH2 == 2) {
                            i4++;
                        }
                    }
                    if (i4 != 0) {
                        c1336a.f(iB);
                        int[] iArr4 = this.h;
                        int length3 = iArr4 == null ? 0 : iArr4.length;
                        int[] iArr5 = new int[i4 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.h, 0, iArr5, 0, length3);
                        }
                        while (c1336a.a() > 0) {
                            int iH3 = c1336a.h();
                            if (iH3 == 1 || iH3 == 2) {
                                iArr5[length3] = iH3;
                                length3++;
                            }
                        }
                        this.h = iArr5;
                    }
                    c1336a.c(iD);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$k */
    public static final class k extends AbstractC1443e {
        public long b;
        public long c;
        public long d;
        public long e;

        public k() {
            d();
        }

        public k d() {
            this.b = 432000000L;
            this.c = 86400000L;
            this.d = 10000L;
            this.e = 3600000L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            long j = this.b;
            if (j != 432000000) {
                c1363b.d(1, j);
            }
            long j2 = this.c;
            if (j2 != 86400000) {
                c1363b.d(2, j2);
            }
            long j3 = this.d;
            if (j3 != 10000) {
                c1363b.d(3, j3);
            }
            long j4 = this.e;
            if (j4 != 3600000) {
                c1363b.d(4, j4);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            long j = this.b;
            if (j != 432000000) {
                iA += C1363b.a(1, j);
            }
            long j2 = this.c;
            if (j2 != 86400000) {
                iA += C1363b.a(2, j2);
            }
            long j3 = this.d;
            if (j3 != 10000) {
                iA += C1363b.a(3, j3);
            }
            long j4 = this.e;
            return j4 != 3600000 ? iA + C1363b.a(4, j4) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public k a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.i();
                } else if (iR == 16) {
                    this.c = c1336a.i();
                } else if (iR == 24) {
                    this.d = c1336a.i();
                } else if (iR != 32) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.e = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$l */
    public static final class l extends AbstractC1443e {
        public long b;
        public String c;
        public int[] d;
        public long e;
        public int f;

        public l() {
            d();
        }

        public l d() {
            this.b = 0L;
            this.c = "";
            this.d = C1497g.a;
            this.e = 259200L;
            this.f = 10;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            c1363b.b(2, this.c);
            int[] iArr = this.d;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.d;
                    if (i >= iArr2.length) {
                        break;
                    }
                    c1363b.d(3, iArr2[i]);
                    i++;
                }
            }
            c1363b.d(4, this.e);
            c1363b.d(5, this.f);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int[] iArr;
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
            int[] iArr2 = this.d;
            if (iArr2 != null && iArr2.length > 0) {
                int i = 0;
                int iA2 = 0;
                while (true) {
                    iArr = this.d;
                    if (i >= iArr.length) {
                        break;
                    }
                    iA2 += C1363b.a(iArr[i]);
                    i++;
                }
                iA = iA + iA2 + (iArr.length * 1);
            }
            return iA + C1363b.a(4, this.e) + C1363b.a(5, this.f);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public l a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.i();
                } else if (iR == 18) {
                    this.c = c1336a.q();
                } else if (iR == 24) {
                    int iA = C1497g.a(c1336a, 24);
                    int[] iArr = this.d;
                    int length = iArr == null ? 0 : iArr.length;
                    int i = iA + length;
                    int[] iArr2 = new int[i];
                    if (length != 0) {
                        System.arraycopy(this.d, 0, iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        iArr2[length] = c1336a.h();
                        c1336a.r();
                        length++;
                    }
                    iArr2[length] = c1336a.h();
                    this.d = iArr2;
                } else if (iR == 26) {
                    int iD = c1336a.d(c1336a.m());
                    int iB = c1336a.b();
                    int i2 = 0;
                    while (c1336a.a() > 0) {
                        c1336a.h();
                        i2++;
                    }
                    c1336a.f(iB);
                    int[] iArr3 = this.d;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = i2 + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(this.d, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        iArr4[length2] = c1336a.h();
                        length2++;
                    }
                    this.d = iArr4;
                    c1336a.c(iD);
                } else if (iR == 32) {
                    this.e = c1336a.i();
                } else if (iR != 40) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.f = c1336a.h();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$m */
    public static final class m extends AbstractC1443e {
        public long b;

        public m() {
            d();
        }

        public m d() {
            this.b = WorkRequest.MAX_BACKOFF_MILLIS;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public m a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR != 8) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.b = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$n */
    public static final class n extends AbstractC1443e {
        public o b;
        public o c;

        public n() {
            d();
        }

        public n d() {
            this.b = null;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            o oVar = this.b;
            if (oVar != null) {
                c1363b.b(1, oVar);
            }
            o oVar2 = this.c;
            if (oVar2 != null) {
                c1363b.b(2, oVar2);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            o oVar = this.b;
            if (oVar != null) {
                iA += C1363b.a(1, oVar);
            }
            o oVar2 = this.c;
            return oVar2 != null ? iA + C1363b.a(2, oVar2) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public n a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 10) {
                    if (this.b == null) {
                        this.b = new o();
                    }
                    c1336a.a(this.b);
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new o();
                    }
                    c1336a.a(this.c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$o */
    public static final class o extends AbstractC1443e {
        public int b;
        public long c;

        public o() {
            d();
        }

        public o d() {
            this.b = 100;
            this.c = 60L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            int i = this.b;
            if (i != 100) {
                c1363b.d(1, i);
            }
            long j = this.c;
            if (j != 60) {
                c1363b.d(2, j);
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a();
            int i = this.b;
            if (i != 100) {
                iA += C1363b.a(1, i);
            }
            long j = this.c;
            return j != 60 ? iA + C1363b.a(2, j) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public o a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.h();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$p */
    public static final class p extends AbstractC1443e {
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public s[] n;
        public boolean o;

        public p() {
            d();
        }

        public p d() {
            this.b = true;
            this.c = true;
            this.d = true;
            this.e = true;
            this.f = 10000;
            this.g = 1000;
            this.h = 1000;
            this.i = Constants.ControllerParameters.GLOBAL_RUNTIME;
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = s.e();
            this.o = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.b);
            c1363b.b(2, this.c);
            c1363b.b(3, this.d);
            c1363b.b(4, this.e);
            c1363b.d(5, this.f);
            c1363b.d(6, this.g);
            c1363b.d(7, this.h);
            c1363b.d(8, this.i);
            c1363b.b(9, this.j);
            c1363b.b(10, this.k);
            c1363b.b(11, this.l);
            c1363b.b(12, this.m);
            s[] sVarArr = this.n;
            if (sVarArr != null && sVarArr.length > 0) {
                int i = 0;
                while (true) {
                    s[] sVarArr2 = this.n;
                    if (i >= sVarArr2.length) {
                        break;
                    }
                    s sVar = sVarArr2[i];
                    if (sVar != null) {
                        c1363b.b(13, sVar);
                    }
                    i++;
                }
            }
            c1363b.b(14, this.o);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c) + C1363b.a(3, this.d) + C1363b.a(4, this.e) + C1363b.a(5, this.f) + C1363b.a(6, this.g) + C1363b.a(7, this.h) + C1363b.a(8, this.i) + C1363b.a(9, this.j) + C1363b.a(10, this.k) + C1363b.a(11, this.l) + C1363b.a(12, this.m);
            s[] sVarArr = this.n;
            if (sVarArr != null && sVarArr.length > 0) {
                int i = 0;
                while (true) {
                    s[] sVarArr2 = this.n;
                    if (i >= sVarArr2.length) {
                        break;
                    }
                    s sVar = sVarArr2[i];
                    if (sVar != null) {
                        iA += C1363b.a(13, sVar);
                    }
                    i++;
                }
            }
            return iA + C1363b.a(14, this.o);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public p a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                switch (iR) {
                    case 0:
                        return this;
                    case 8:
                        this.b = c1336a.d();
                        break;
                    case 16:
                        this.c = c1336a.d();
                        break;
                    case 24:
                        this.d = c1336a.d();
                        break;
                    case 32:
                        this.e = c1336a.d();
                        break;
                    case 40:
                        this.f = c1336a.h();
                        break;
                    case 48:
                        this.g = c1336a.h();
                        break;
                    case 56:
                        this.h = c1336a.h();
                        break;
                    case 64:
                        this.i = c1336a.h();
                        break;
                    case 72:
                        this.j = c1336a.d();
                        break;
                    case 80:
                        this.k = c1336a.d();
                        break;
                    case 88:
                        this.l = c1336a.d();
                        break;
                    case 96:
                        this.m = c1336a.d();
                        break;
                    case 106:
                        int iA = C1497g.a(c1336a, 106);
                        s[] sVarArr = this.n;
                        int length = sVarArr == null ? 0 : sVarArr.length;
                        int i = iA + length;
                        s[] sVarArr2 = new s[i];
                        if (length != 0) {
                            System.arraycopy(this.n, 0, sVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            sVarArr2[length] = new s();
                            c1336a.a(sVarArr2[length]);
                            c1336a.r();
                            length++;
                        }
                        sVarArr2[length] = new s();
                        c1336a.a(sVarArr2[length]);
                        this.n = sVarArr2;
                        break;
                    case 112:
                        this.o = c1336a.d();
                        break;
                    default:
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$q */
    public static final class q extends AbstractC1443e {
        public int b;
        public int c;
        public int d;
        public long e;
        public boolean f;
        public boolean g;
        public boolean h;
        public s[] i;

        public q() {
            d();
        }

        public q d() {
            this.b = 10000;
            this.c = 1000;
            this.d = 100;
            this.e = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            this.f = true;
            this.g = false;
            this.h = true;
            this.i = s.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            c1363b.d(2, this.c);
            c1363b.d(3, this.d);
            c1363b.d(4, this.e);
            c1363b.b(5, this.f);
            c1363b.b(6, this.g);
            c1363b.b(7, this.h);
            s[] sVarArr = this.i;
            if (sVarArr != null && sVarArr.length > 0) {
                int i = 0;
                while (true) {
                    s[] sVarArr2 = this.i;
                    if (i >= sVarArr2.length) {
                        break;
                    }
                    s sVar = sVarArr2[i];
                    if (sVar != null) {
                        c1363b.b(8, sVar);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c) + C1363b.a(3, this.d) + C1363b.a(4, this.e) + C1363b.a(5, this.f) + C1363b.a(6, this.g) + C1363b.a(7, this.h);
            s[] sVarArr = this.i;
            if (sVarArr != null && sVarArr.length > 0) {
                int i = 0;
                while (true) {
                    s[] sVarArr2 = this.i;
                    if (i >= sVarArr2.length) {
                        break;
                    }
                    s sVar = sVarArr2[i];
                    if (sVar != null) {
                        iA += C1363b.a(8, sVar);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public q a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.h();
                } else if (iR == 16) {
                    this.c = c1336a.h();
                } else if (iR == 24) {
                    this.d = c1336a.h();
                } else if (iR == 32) {
                    this.e = c1336a.i();
                } else if (iR == 40) {
                    this.f = c1336a.d();
                } else if (iR == 48) {
                    this.g = c1336a.d();
                } else if (iR == 56) {
                    this.h = c1336a.d();
                } else if (iR != 66) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 66);
                    s[] sVarArr = this.i;
                    int length = sVarArr == null ? 0 : sVarArr.length;
                    int i = iA + length;
                    s[] sVarArr2 = new s[i];
                    if (length != 0) {
                        System.arraycopy(this.i, 0, sVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        sVarArr2[length] = new s();
                        c1336a.a(sVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    sVarArr2[length] = new s();
                    c1336a.a(sVarArr2[length]);
                    this.i = sVarArr2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$r */
    public static final class r extends AbstractC1443e {
        public boolean b;
        public boolean c;

        public r() {
            d();
        }

        public r d() {
            this.b = true;
            this.c = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.b(1, this.b);
            c1363b.b(2, this.c);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public r a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.d();
                } else if (iR != 16) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.c = c1336a.d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$s */
    public static final class s extends AbstractC1443e {
        private static volatile s[] b;
        public int c;
        public String d;

        public s() {
            d();
        }

        public static s[] e() {
            if (b == null) {
                synchronized (C1390c.a) {
                    if (b == null) {
                        b = new s[0];
                    }
                }
            }
            return b;
        }

        public s d() {
            this.c = 0;
            this.d = "";
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.c);
            c1363b.b(2, this.d);
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            return super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public s a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    int iH = c1336a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.c = iH;
                    }
                } else if (iR != 18) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    this.d = c1336a.q();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$t */
    public static final class t extends AbstractC1443e {
        public long b;
        public boolean c;
        public a[] d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nq$t$a */
        public static final class a extends AbstractC1443e {
            private static volatile a[] b;
            public long c;
            public long d;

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
                this.c = 0L;
                this.d = 0L;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public void a(C1363b c1363b) throws IOException {
                c1363b.d(1, this.c);
                c1363b.d(2, this.d);
                super.a(c1363b);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            protected int a() {
                return super.a() + C1363b.a(1, this.c) + C1363b.a(2, this.d);
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC1443e
            public a a(C1336a c1336a) throws IOException {
                while (true) {
                    int iR = c1336a.r();
                    if (iR == 0) {
                        return this;
                    }
                    if (iR == 8) {
                        this.c = c1336a.i();
                    } else if (iR != 16) {
                        if (!C1497g.b(c1336a, iR)) {
                            return this;
                        }
                    } else {
                        this.d = c1336a.i();
                    }
                }
            }
        }

        public t() {
            d();
        }

        public t d() {
            this.b = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
            this.c = false;
            this.d = a.e();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public void a(C1363b c1363b) throws IOException {
            c1363b.d(1, this.b);
            c1363b.b(2, this.c);
            a[] aVarArr = this.d;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.d;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        c1363b.b(5, aVar);
                    }
                    i++;
                }
            }
            super.a(c1363b);
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        protected int a() {
            int iA = super.a() + C1363b.a(1, this.b) + C1363b.a(2, this.c);
            a[] aVarArr = this.d;
            if (aVarArr != null && aVarArr.length > 0) {
                int i = 0;
                while (true) {
                    a[] aVarArr2 = this.d;
                    if (i >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i];
                    if (aVar != null) {
                        iA += C1363b.a(5, aVar);
                    }
                    i++;
                }
            }
            return iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC1443e
        public t a(C1336a c1336a) throws IOException {
            while (true) {
                int iR = c1336a.r();
                if (iR == 0) {
                    return this;
                }
                if (iR == 8) {
                    this.b = c1336a.i();
                } else if (iR == 16) {
                    this.c = c1336a.d();
                } else if (iR != 42) {
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                } else {
                    int iA = C1497g.a(c1336a, 42);
                    a[] aVarArr = this.d;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iA + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(this.d, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        aVarArr2[length] = new a();
                        c1336a.a(aVarArr2[length]);
                        c1336a.r();
                        length++;
                    }
                    aVarArr2[length] = new a();
                    c1336a.a(aVarArr2[length]);
                    this.d = aVarArr2;
                }
            }
        }
    }

    public C1702nq() {
        d();
    }

    public C1702nq d() {
        this.b = "";
        this.c = 0L;
        String[] strArr = C1497g.f;
        this.d = strArr;
        this.e = "";
        this.f = "";
        this.g = strArr;
        this.h = strArr;
        this.i = strArr;
        this.j = strArr;
        this.k = null;
        this.l = g.e();
        this.m = null;
        this.n = null;
        this.o = j.e();
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = false;
        this.t = "";
        this.u = "";
        this.v = C1497g.f;
        this.w = null;
        this.x = false;
        this.y = h.e();
        this.z = null;
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = 0L;
        this.F = 0L;
        this.G = false;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED;
        this.L = 1;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = "null";
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = C1497g.f;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public void a(C1363b c1363b) throws IOException {
        if (!this.b.equals("")) {
            c1363b.b(1, this.b);
        }
        c1363b.d(3, this.c);
        String[] strArr = this.d;
        int i2 = 0;
        if (strArr != null && strArr.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.d;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    c1363b.b(4, str);
                }
                i3++;
            }
        }
        if (!this.e.equals("")) {
            c1363b.b(5, this.e);
        }
        if (!this.f.equals("")) {
            c1363b.b(6, this.f);
        }
        String[] strArr3 = this.g;
        if (strArr3 != null && strArr3.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr4 = this.g;
                if (i4 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i4];
                if (str2 != null) {
                    c1363b.b(7, str2);
                }
                i4++;
            }
        }
        String[] strArr5 = this.h;
        if (strArr5 != null && strArr5.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr6 = this.h;
                if (i5 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i5];
                if (str3 != null) {
                    c1363b.b(8, str3);
                }
                i5++;
            }
        }
        String[] strArr7 = this.i;
        if (strArr7 != null && strArr7.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr8 = this.i;
                if (i6 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i6];
                if (str4 != null) {
                    c1363b.b(9, str4);
                }
                i6++;
            }
        }
        e eVar = this.k;
        if (eVar != null) {
            c1363b.b(10, eVar);
        }
        g[] gVarArr = this.l;
        if (gVarArr != null && gVarArr.length > 0) {
            int i7 = 0;
            while (true) {
                g[] gVarArr2 = this.l;
                if (i7 >= gVarArr2.length) {
                    break;
                }
                g gVar = gVarArr2[i7];
                if (gVar != null) {
                    c1363b.b(11, gVar);
                }
                i7++;
            }
        }
        t tVar = this.m;
        if (tVar != null) {
            c1363b.b(12, tVar);
        }
        l lVar = this.n;
        if (lVar != null) {
            c1363b.b(13, lVar);
        }
        j[] jVarArr = this.o;
        if (jVarArr != null && jVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                j[] jVarArr2 = this.o;
                if (i8 >= jVarArr2.length) {
                    break;
                }
                j jVar = jVarArr2[i8];
                if (jVar != null) {
                    c1363b.b(14, jVar);
                }
                i8++;
            }
        }
        if (!this.p.equals("")) {
            c1363b.b(15, this.p);
        }
        if (!this.q.equals("")) {
            c1363b.b(16, this.q);
        }
        c1363b.b(17, this.s);
        if (!this.t.equals("")) {
            c1363b.b(18, this.t);
        }
        if (!this.u.equals("")) {
            c1363b.b(19, this.u);
        }
        String[] strArr9 = this.v;
        if (strArr9 != null && strArr9.length > 0) {
            int i9 = 0;
            while (true) {
                String[] strArr10 = this.v;
                if (i9 >= strArr10.length) {
                    break;
                }
                String str5 = strArr10[i9];
                if (str5 != null) {
                    c1363b.b(20, str5);
                }
                i9++;
            }
        }
        m mVar = this.w;
        if (mVar != null) {
            c1363b.b(21, mVar);
        }
        boolean z = this.x;
        if (z) {
            c1363b.b(22, z);
        }
        h[] hVarArr = this.y;
        if (hVarArr != null && hVarArr.length > 0) {
            int i10 = 0;
            while (true) {
                h[] hVarArr2 = this.y;
                if (i10 >= hVarArr2.length) {
                    break;
                }
                h hVar = hVarArr2[i10];
                if (hVar != null) {
                    c1363b.b(23, hVar);
                }
                i10++;
            }
        }
        k kVar = this.z;
        if (kVar != null) {
            c1363b.b(24, kVar);
        }
        if (!this.A.equals("")) {
            c1363b.b(25, this.A);
        }
        if (!this.B.equals("")) {
            c1363b.b(26, this.B);
        }
        if (!this.D.equals("")) {
            c1363b.b(27, this.D);
        }
        c1363b.d(28, this.E);
        c1363b.d(29, this.F);
        boolean z2 = this.G;
        if (z2) {
            c1363b.b(30, z2);
        }
        if (!this.C.equals("")) {
            c1363b.b(31, this.C);
        }
        i iVar = this.H;
        if (iVar != null) {
            c1363b.b(32, iVar);
        }
        f fVar = this.I;
        if (fVar != null) {
            c1363b.b(33, fVar);
        }
        a aVar = this.J;
        if (aVar != null) {
            c1363b.b(34, aVar);
        }
        c1363b.d(35, this.K);
        c1363b.d(36, this.L);
        q qVar = this.M;
        if (qVar != null) {
            c1363b.b(37, qVar);
        }
        p pVar = this.N;
        if (pVar != null) {
            c1363b.b(38, pVar);
        }
        p pVar2 = this.O;
        if (pVar2 != null) {
            c1363b.b(39, pVar2);
        }
        c1363b.b(40, this.Q);
        n nVar = this.R;
        if (nVar != null) {
            c1363b.b(41, nVar);
        }
        b bVar = this.S;
        if (bVar != null) {
            c1363b.b(42, bVar);
        }
        p pVar3 = this.P;
        if (pVar3 != null) {
            c1363b.b(43, pVar3);
        }
        if (!this.r.equals("")) {
            c1363b.b(44, this.r);
        }
        d dVar = this.T;
        if (dVar != null) {
            c1363b.b(45, dVar);
        }
        String[] strArr11 = this.j;
        if (strArr11 != null && strArr11.length > 0) {
            int i11 = 0;
            while (true) {
                String[] strArr12 = this.j;
                if (i11 >= strArr12.length) {
                    break;
                }
                String str6 = strArr12[i11];
                if (str6 != null) {
                    c1363b.b(46, str6);
                }
                i11++;
            }
        }
        String[] strArr13 = this.U;
        if (strArr13 != null && strArr13.length > 0) {
            while (true) {
                String[] strArr14 = this.U;
                if (i2 >= strArr14.length) {
                    break;
                }
                String str7 = strArr14[i2];
                if (str7 != null) {
                    c1363b.b(47, str7);
                }
                i2++;
            }
        }
        super.a(c1363b);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    protected int a() {
        int iA = super.a();
        if (!this.b.equals("")) {
            iA += C1363b.a(1, this.b);
        }
        int iA2 = iA + C1363b.a(3, this.c);
        String[] strArr = this.d;
        int i2 = 0;
        if (strArr != null && strArr.length > 0) {
            int i3 = 0;
            int iA3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.d;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    i4++;
                    iA3 += C1363b.a(str);
                }
                i3++;
            }
            iA2 = iA2 + iA3 + (i4 * 1);
        }
        if (!this.e.equals("")) {
            iA2 += C1363b.a(5, this.e);
        }
        if (!this.f.equals("")) {
            iA2 += C1363b.a(6, this.f);
        }
        String[] strArr3 = this.g;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            int iA4 = 0;
            int i6 = 0;
            while (true) {
                String[] strArr4 = this.g;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    i6++;
                    iA4 += C1363b.a(str2);
                }
                i5++;
            }
            iA2 = iA2 + iA4 + (i6 * 1);
        }
        String[] strArr5 = this.h;
        if (strArr5 != null && strArr5.length > 0) {
            int i7 = 0;
            int iA5 = 0;
            int i8 = 0;
            while (true) {
                String[] strArr6 = this.h;
                if (i7 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i7];
                if (str3 != null) {
                    i8++;
                    iA5 += C1363b.a(str3);
                }
                i7++;
            }
            iA2 = iA2 + iA5 + (i8 * 1);
        }
        String[] strArr7 = this.i;
        if (strArr7 != null && strArr7.length > 0) {
            int i9 = 0;
            int iA6 = 0;
            int i10 = 0;
            while (true) {
                String[] strArr8 = this.i;
                if (i9 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i9];
                if (str4 != null) {
                    i10++;
                    iA6 += C1363b.a(str4);
                }
                i9++;
            }
            iA2 = iA2 + iA6 + (i10 * 1);
        }
        e eVar = this.k;
        if (eVar != null) {
            iA2 += C1363b.a(10, eVar);
        }
        g[] gVarArr = this.l;
        if (gVarArr != null && gVarArr.length > 0) {
            int i11 = 0;
            while (true) {
                g[] gVarArr2 = this.l;
                if (i11 >= gVarArr2.length) {
                    break;
                }
                g gVar = gVarArr2[i11];
                if (gVar != null) {
                    iA2 += C1363b.a(11, gVar);
                }
                i11++;
            }
        }
        t tVar = this.m;
        if (tVar != null) {
            iA2 += C1363b.a(12, tVar);
        }
        l lVar = this.n;
        if (lVar != null) {
            iA2 += C1363b.a(13, lVar);
        }
        j[] jVarArr = this.o;
        if (jVarArr != null && jVarArr.length > 0) {
            int i12 = 0;
            while (true) {
                j[] jVarArr2 = this.o;
                if (i12 >= jVarArr2.length) {
                    break;
                }
                j jVar = jVarArr2[i12];
                if (jVar != null) {
                    iA2 += C1363b.a(14, jVar);
                }
                i12++;
            }
        }
        if (!this.p.equals("")) {
            iA2 += C1363b.a(15, this.p);
        }
        if (!this.q.equals("")) {
            iA2 += C1363b.a(16, this.q);
        }
        int iA7 = iA2 + C1363b.a(17, this.s);
        if (!this.t.equals("")) {
            iA7 += C1363b.a(18, this.t);
        }
        if (!this.u.equals("")) {
            iA7 += C1363b.a(19, this.u);
        }
        String[] strArr9 = this.v;
        if (strArr9 != null && strArr9.length > 0) {
            int i13 = 0;
            int iA8 = 0;
            int i14 = 0;
            while (true) {
                String[] strArr10 = this.v;
                if (i13 >= strArr10.length) {
                    break;
                }
                String str5 = strArr10[i13];
                if (str5 != null) {
                    i14++;
                    iA8 += C1363b.a(str5);
                }
                i13++;
            }
            iA7 = iA7 + iA8 + (i14 * 2);
        }
        m mVar = this.w;
        if (mVar != null) {
            iA7 += C1363b.a(21, mVar);
        }
        boolean z = this.x;
        if (z) {
            iA7 += C1363b.a(22, z);
        }
        h[] hVarArr = this.y;
        if (hVarArr != null && hVarArr.length > 0) {
            int i15 = 0;
            while (true) {
                h[] hVarArr2 = this.y;
                if (i15 >= hVarArr2.length) {
                    break;
                }
                h hVar = hVarArr2[i15];
                if (hVar != null) {
                    iA7 += C1363b.a(23, hVar);
                }
                i15++;
            }
        }
        k kVar = this.z;
        if (kVar != null) {
            iA7 += C1363b.a(24, kVar);
        }
        if (!this.A.equals("")) {
            iA7 += C1363b.a(25, this.A);
        }
        if (!this.B.equals("")) {
            iA7 += C1363b.a(26, this.B);
        }
        if (!this.D.equals("")) {
            iA7 += C1363b.a(27, this.D);
        }
        int iA9 = iA7 + C1363b.a(28, this.E) + C1363b.a(29, this.F);
        boolean z2 = this.G;
        if (z2) {
            iA9 += C1363b.a(30, z2);
        }
        if (!this.C.equals("")) {
            iA9 += C1363b.a(31, this.C);
        }
        i iVar = this.H;
        if (iVar != null) {
            iA9 += C1363b.a(32, iVar);
        }
        f fVar = this.I;
        if (fVar != null) {
            iA9 += C1363b.a(33, fVar);
        }
        a aVar = this.J;
        if (aVar != null) {
            iA9 += C1363b.a(34, aVar);
        }
        int iA10 = iA9 + C1363b.a(35, this.K) + C1363b.a(36, this.L);
        q qVar = this.M;
        if (qVar != null) {
            iA10 += C1363b.a(37, qVar);
        }
        p pVar = this.N;
        if (pVar != null) {
            iA10 += C1363b.a(38, pVar);
        }
        p pVar2 = this.O;
        if (pVar2 != null) {
            iA10 += C1363b.a(39, pVar2);
        }
        int iA11 = iA10 + C1363b.a(40, this.Q);
        n nVar = this.R;
        if (nVar != null) {
            iA11 += C1363b.a(41, nVar);
        }
        b bVar = this.S;
        if (bVar != null) {
            iA11 += C1363b.a(42, bVar);
        }
        p pVar3 = this.P;
        if (pVar3 != null) {
            iA11 += C1363b.a(43, pVar3);
        }
        if (!this.r.equals("")) {
            iA11 += C1363b.a(44, this.r);
        }
        d dVar = this.T;
        if (dVar != null) {
            iA11 += C1363b.a(45, dVar);
        }
        String[] strArr11 = this.j;
        if (strArr11 != null && strArr11.length > 0) {
            int i16 = 0;
            int iA12 = 0;
            int i17 = 0;
            while (true) {
                String[] strArr12 = this.j;
                if (i16 >= strArr12.length) {
                    break;
                }
                String str6 = strArr12[i16];
                if (str6 != null) {
                    i17++;
                    iA12 += C1363b.a(str6);
                }
                i16++;
            }
            iA11 = iA11 + iA12 + (i17 * 2);
        }
        String[] strArr13 = this.U;
        if (strArr13 == null || strArr13.length <= 0) {
            return iA11;
        }
        int iA13 = 0;
        int i18 = 0;
        while (true) {
            String[] strArr14 = this.U;
            if (i2 >= strArr14.length) {
                return iA11 + iA13 + (i18 * 2);
            }
            String str7 = strArr14[i2];
            if (str7 != null) {
                i18++;
                iA13 += C1363b.a(str7);
            }
            i2++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1443e
    public C1702nq a(C1336a c1336a) throws IOException {
        while (true) {
            int iR = c1336a.r();
            switch (iR) {
                case 0:
                    return this;
                case 10:
                    this.b = c1336a.q();
                    break;
                case 24:
                    this.c = c1336a.i();
                    break;
                case 34:
                    int iA = C1497g.a(c1336a, 34);
                    String[] strArr = this.d;
                    int length = strArr == null ? 0 : strArr.length;
                    int i2 = iA + length;
                    String[] strArr2 = new String[i2];
                    if (length != 0) {
                        System.arraycopy(this.d, 0, strArr2, 0, length);
                    }
                    while (length < i2 - 1) {
                        strArr2[length] = c1336a.q();
                        c1336a.r();
                        length++;
                    }
                    strArr2[length] = c1336a.q();
                    this.d = strArr2;
                    break;
                case 42:
                    this.e = c1336a.q();
                    break;
                case 50:
                    this.f = c1336a.q();
                    break;
                case 58:
                    int iA2 = C1497g.a(c1336a, 58);
                    String[] strArr3 = this.g;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i3 = iA2 + length2;
                    String[] strArr4 = new String[i3];
                    if (length2 != 0) {
                        System.arraycopy(this.g, 0, strArr4, 0, length2);
                    }
                    while (length2 < i3 - 1) {
                        strArr4[length2] = c1336a.q();
                        c1336a.r();
                        length2++;
                    }
                    strArr4[length2] = c1336a.q();
                    this.g = strArr4;
                    break;
                case 66:
                    int iA3 = C1497g.a(c1336a, 66);
                    String[] strArr5 = this.h;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i4 = iA3 + length3;
                    String[] strArr6 = new String[i4];
                    if (length3 != 0) {
                        System.arraycopy(this.h, 0, strArr6, 0, length3);
                    }
                    while (length3 < i4 - 1) {
                        strArr6[length3] = c1336a.q();
                        c1336a.r();
                        length3++;
                    }
                    strArr6[length3] = c1336a.q();
                    this.h = strArr6;
                    break;
                case 74:
                    int iA4 = C1497g.a(c1336a, 74);
                    String[] strArr7 = this.i;
                    int length4 = strArr7 == null ? 0 : strArr7.length;
                    int i5 = iA4 + length4;
                    String[] strArr8 = new String[i5];
                    if (length4 != 0) {
                        System.arraycopy(this.i, 0, strArr8, 0, length4);
                    }
                    while (length4 < i5 - 1) {
                        strArr8[length4] = c1336a.q();
                        c1336a.r();
                        length4++;
                    }
                    strArr8[length4] = c1336a.q();
                    this.i = strArr8;
                    break;
                case 82:
                    if (this.k == null) {
                        this.k = new e();
                    }
                    c1336a.a(this.k);
                    break;
                case 90:
                    int iA5 = C1497g.a(c1336a, 90);
                    g[] gVarArr = this.l;
                    int length5 = gVarArr == null ? 0 : gVarArr.length;
                    int i6 = iA5 + length5;
                    g[] gVarArr2 = new g[i6];
                    if (length5 != 0) {
                        System.arraycopy(this.l, 0, gVarArr2, 0, length5);
                    }
                    while (length5 < i6 - 1) {
                        gVarArr2[length5] = new g();
                        c1336a.a(gVarArr2[length5]);
                        c1336a.r();
                        length5++;
                    }
                    gVarArr2[length5] = new g();
                    c1336a.a(gVarArr2[length5]);
                    this.l = gVarArr2;
                    break;
                case 98:
                    if (this.m == null) {
                        this.m = new t();
                    }
                    c1336a.a(this.m);
                    break;
                case 106:
                    if (this.n == null) {
                        this.n = new l();
                    }
                    c1336a.a(this.n);
                    break;
                case 114:
                    int iA6 = C1497g.a(c1336a, 114);
                    j[] jVarArr = this.o;
                    int length6 = jVarArr == null ? 0 : jVarArr.length;
                    int i7 = iA6 + length6;
                    j[] jVarArr2 = new j[i7];
                    if (length6 != 0) {
                        System.arraycopy(this.o, 0, jVarArr2, 0, length6);
                    }
                    while (length6 < i7 - 1) {
                        jVarArr2[length6] = new j();
                        c1336a.a(jVarArr2[length6]);
                        c1336a.r();
                        length6++;
                    }
                    jVarArr2[length6] = new j();
                    c1336a.a(jVarArr2[length6]);
                    this.o = jVarArr2;
                    break;
                case 122:
                    this.p = c1336a.q();
                    break;
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                    this.q = c1336a.q();
                    break;
                case 136:
                    this.s = c1336a.d();
                    break;
                case 146:
                    this.t = c1336a.q();
                    break;
                case 154:
                    this.u = c1336a.q();
                    break;
                case 162:
                    int iA7 = C1497g.a(c1336a, 162);
                    String[] strArr9 = this.v;
                    int length7 = strArr9 == null ? 0 : strArr9.length;
                    int i8 = iA7 + length7;
                    String[] strArr10 = new String[i8];
                    if (length7 != 0) {
                        System.arraycopy(this.v, 0, strArr10, 0, length7);
                    }
                    while (length7 < i8 - 1) {
                        strArr10[length7] = c1336a.q();
                        c1336a.r();
                        length7++;
                    }
                    strArr10[length7] = c1336a.q();
                    this.v = strArr10;
                    break;
                case 170:
                    if (this.w == null) {
                        this.w = new m();
                    }
                    c1336a.a(this.w);
                    break;
                case 176:
                    this.x = c1336a.d();
                    break;
                case 186:
                    int iA8 = C1497g.a(c1336a, 186);
                    h[] hVarArr = this.y;
                    int length8 = hVarArr == null ? 0 : hVarArr.length;
                    int i9 = iA8 + length8;
                    h[] hVarArr2 = new h[i9];
                    if (length8 != 0) {
                        System.arraycopy(this.y, 0, hVarArr2, 0, length8);
                    }
                    while (length8 < i9 - 1) {
                        hVarArr2[length8] = new h();
                        c1336a.a(hVarArr2[length8]);
                        c1336a.r();
                        length8++;
                    }
                    hVarArr2[length8] = new h();
                    c1336a.a(hVarArr2[length8]);
                    this.y = hVarArr2;
                    break;
                case 194:
                    if (this.z == null) {
                        this.z = new k();
                    }
                    c1336a.a(this.z);
                    break;
                case 202:
                    this.A = c1336a.q();
                    break;
                case 210:
                    this.B = c1336a.q();
                    break;
                case 218:
                    this.D = c1336a.q();
                    break;
                case 224:
                    this.E = c1336a.i();
                    break;
                case 232:
                    this.F = c1336a.i();
                    break;
                case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                    this.G = c1336a.d();
                    break;
                case 250:
                    this.C = c1336a.q();
                    break;
                case 258:
                    if (this.H == null) {
                        this.H = new i();
                    }
                    c1336a.a(this.H);
                    break;
                case 266:
                    if (this.I == null) {
                        this.I = new f();
                    }
                    c1336a.a(this.I);
                    break;
                case 274:
                    if (this.J == null) {
                        this.J = new a();
                    }
                    c1336a.a(this.J);
                    break;
                case 280:
                    this.K = c1336a.h();
                    break;
                case 288:
                    this.L = c1336a.h();
                    break;
                case 298:
                    if (this.M == null) {
                        this.M = new q();
                    }
                    c1336a.a(this.M);
                    break;
                case 306:
                    if (this.N == null) {
                        this.N = new p();
                    }
                    c1336a.a(this.N);
                    break;
                case 314:
                    if (this.O == null) {
                        this.O = new p();
                    }
                    c1336a.a(this.O);
                    break;
                case 322:
                    this.Q = c1336a.q();
                    break;
                case 330:
                    if (this.R == null) {
                        this.R = new n();
                    }
                    c1336a.a(this.R);
                    break;
                case 338:
                    if (this.S == null) {
                        this.S = new b();
                    }
                    c1336a.a(this.S);
                    break;
                case 346:
                    if (this.P == null) {
                        this.P = new p();
                    }
                    c1336a.a(this.P);
                    break;
                case 354:
                    this.r = c1336a.q();
                    break;
                case 362:
                    if (this.T == null) {
                        this.T = new d();
                    }
                    c1336a.a(this.T);
                    break;
                case 370:
                    int iA9 = C1497g.a(c1336a, 370);
                    String[] strArr11 = this.j;
                    int length9 = strArr11 == null ? 0 : strArr11.length;
                    int i10 = iA9 + length9;
                    String[] strArr12 = new String[i10];
                    if (length9 != 0) {
                        System.arraycopy(this.j, 0, strArr12, 0, length9);
                    }
                    while (length9 < i10 - 1) {
                        strArr12[length9] = c1336a.q();
                        c1336a.r();
                        length9++;
                    }
                    strArr12[length9] = c1336a.q();
                    this.j = strArr12;
                    break;
                case 378:
                    int iA10 = C1497g.a(c1336a, 378);
                    String[] strArr13 = this.U;
                    int length10 = strArr13 == null ? 0 : strArr13.length;
                    int i11 = iA10 + length10;
                    String[] strArr14 = new String[i11];
                    if (length10 != 0) {
                        System.arraycopy(this.U, 0, strArr14, 0, length10);
                    }
                    while (length10 < i11 - 1) {
                        strArr14[length10] = c1336a.q();
                        c1336a.r();
                        length10++;
                    }
                    strArr14[length10] = c1336a.q();
                    this.U = strArr14;
                    break;
                default:
                    if (!C1497g.b(c1336a, iR)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    public static C1702nq a(byte[] bArr) throws C1417d {
        return (C1702nq) AbstractC1443e.a(new C1702nq(), bArr);
    }
}
