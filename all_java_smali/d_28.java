package com.bytedance.sdk.a.b.a.e;

import com.bytedance.sdk.a.a.s;
import com.vungle.warren.model.CookieDBAdapter;
import com.yodo1.nohttp.Headers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class d {
    static final c[] a = {new c(c.f, ""), new c(c.c, "GET"), new c(c.c, "POST"), new c(c.d, "/"), new c(c.d, "/index.html"), new c(c.e, "http"), new c(c.e, "https"), new c(c.b, "200"), new c(c.b, "204"), new c(c.b, "206"), new c(c.b, "304"), new c(c.b, "400"), new c(c.b, "404"), new c(c.b, "500"), new c("accept-charset", ""), new c("accept-encoding", Headers.HEAD_VALUE_ACCEPT_ENCODING_GZIP_DEFLATE), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c(CookieDBAdapter.CookieColumns.TABLE_NAME, ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
    static final Map<com.bytedance.sdk.a.a.f, Integer> b = a();

    /* JADX INFO: compiled from: Hpack.java */
    static final class a {
        c[] a;
        int b;
        int c;
        int d;
        private final List<c> e;
        private final com.bytedance.sdk.a.a.e f;
        private final int g;
        private int h;

        a(int i, s sVar) {
            this(i, i, sVar);
        }

        a(int i, int i2, s sVar) {
            this.e = new ArrayList();
            c[] cVarArr = new c[8];
            this.a = cVarArr;
            this.b = cVarArr.length - 1;
            this.c = 0;
            this.d = 0;
            this.g = i;
            this.h = i2;
            this.f = com.bytedance.sdk.a.a.l.a(sVar);
        }

        private void d() {
            int i = this.h;
            int i2 = this.d;
            if (i < i2) {
                if (i == 0) {
                    e();
                } else {
                    a(i2 - i);
                }
            }
        }

        private void e() {
            Arrays.fill(this.a, (Object) null);
            this.b = this.a.length - 1;
            this.c = 0;
            this.d = 0;
        }

        private int a(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.a.length;
                while (true) {
                    length--;
                    if (length < this.b || i <= 0) {
                        break;
                    }
                    i -= this.a[length].i;
                    this.d -= this.a[length].i;
                    this.c--;
                    i2++;
                }
                c[] cVarArr = this.a;
                int i3 = this.b;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.c);
                this.b += i2;
            }
            return i2;
        }

        void a() throws IOException {
            while (!this.f.e()) {
                int iH = this.f.h() & 255;
                if (iH == 128) {
                    throw new IOException("index == 0");
                }
                if ((iH & 128) == 128) {
                    b(a(iH, 127) - 1);
                } else if (iH == 64) {
                    g();
                } else if ((iH & 64) == 64) {
                    e(a(iH, 63) - 1);
                } else if ((iH & 32) == 32) {
                    int iA = a(iH, 31);
                    this.h = iA;
                    if (iA < 0 || iA > this.g) {
                        throw new IOException("Invalid dynamic table size update " + this.h);
                    }
                    d();
                } else if (iH == 16 || iH == 0) {
                    f();
                } else {
                    d(a(iH, 15) - 1);
                }
            }
        }

        public List<c> b() {
            ArrayList arrayList = new ArrayList(this.e);
            this.e.clear();
            return arrayList;
        }

        private void b(int i) throws IOException {
            if (g(i)) {
                this.e.add(d.a[i]);
                return;
            }
            int iC = c(i - d.a.length);
            if (iC >= 0) {
                c[] cVarArr = this.a;
                if (iC <= cVarArr.length - 1) {
                    this.e.add(cVarArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int c(int i) {
            return this.b + 1 + i;
        }

        private void d(int i) throws IOException {
            this.e.add(new c(f(i), c()));
        }

        private void f() throws IOException {
            this.e.add(new c(d.a(c()), c()));
        }

        private void e(int i) throws IOException {
            a(-1, new c(f(i), c()));
        }

        private void g() throws IOException {
            a(-1, new c(d.a(c()), c()));
        }

        private com.bytedance.sdk.a.a.f f(int i) {
            if (g(i)) {
                return d.a[i].g;
            }
            return this.a[c(i - d.a.length)].g;
        }

        private boolean g(int i) {
            return i >= 0 && i <= d.a.length - 1;
        }

        private void a(int i, c cVar) {
            this.e.add(cVar);
            int i2 = cVar.i;
            if (i != -1) {
                i2 -= this.a[c(i)].i;
            }
            int i3 = this.h;
            if (i2 > i3) {
                e();
                return;
            }
            int iA = a((this.d + i2) - i3);
            if (i == -1) {
                int i4 = this.c + 1;
                c[] cVarArr = this.a;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.b = this.a.length - 1;
                    this.a = cVarArr2;
                }
                int i5 = this.b;
                this.b = i5 - 1;
                this.a[i5] = cVar;
                this.c++;
            } else {
                this.a[i + c(i) + iA] = cVar;
            }
            this.d += i2;
        }

        private int h() throws IOException {
            return this.f.h() & 255;
        }

        int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iH = h();
                if ((iH & 128) == 0) {
                    return i2 + (iH << i4);
                }
                i2 += (iH & 127) << i4;
                i4 += 7;
            }
        }

        com.bytedance.sdk.a.a.f c() throws IOException {
            int iH = h();
            boolean z = (iH & 128) == 128;
            int iA = a(iH, 127);
            if (z) {
                return com.bytedance.sdk.a.a.f.a(k.a().a(this.f.g(iA)));
            }
            return this.f.c(iA);
        }
    }

    private static Map<com.bytedance.sdk.a.a.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i < cVarArr.length) {
                if (!linkedHashMap.containsKey(cVarArr[i].g)) {
                    linkedHashMap.put(a[i].g, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    static final class b {
        int a;
        int b;
        c[] c;
        int d;
        int e;
        int f;
        private final com.bytedance.sdk.a.a.c g;
        private final boolean h;
        private int i;
        private boolean j;

        b(com.bytedance.sdk.a.a.c cVar) {
            this(4096, true, cVar);
        }

        b(int i, boolean z, com.bytedance.sdk.a.a.c cVar) {
            this.i = Integer.MAX_VALUE;
            c[] cVarArr = new c[8];
            this.c = cVarArr;
            this.d = cVarArr.length - 1;
            this.e = 0;
            this.f = 0;
            this.a = i;
            this.b = i;
            this.h = z;
            this.g = cVar;
        }

        private void a() {
            Arrays.fill(this.c, (Object) null);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
        }

        private int b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    if (length < this.d || i <= 0) {
                        break;
                    }
                    i -= this.c[length].i;
                    this.f -= this.c[length].i;
                    this.e--;
                    i2++;
                }
                c[] cVarArr = this.c;
                int i3 = this.d;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.e);
                c[] cVarArr2 = this.c;
                int i4 = this.d;
                Arrays.fill(cVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.d += i2;
            }
            return i2;
        }

        private void a(c cVar) {
            int i = cVar.i;
            int i2 = this.b;
            if (i > i2) {
                a();
                return;
            }
            b((this.f + i) - i2);
            int i3 = this.e + 1;
            c[] cVarArr = this.c;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.d = this.c.length - 1;
                this.c = cVarArr2;
            }
            int i4 = this.d;
            this.d = i4 - 1;
            this.c[i4] = cVar;
            this.e++;
            this.f += i;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006c  */
        void a(List<c> list) throws IOException {
            int length;
            int length2;
            if (this.j) {
                int i = this.i;
                if (i < this.b) {
                    a(i, 31, 32);
                }
                this.j = false;
                this.i = Integer.MAX_VALUE;
                a(this.b, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = list.get(i2);
                com.bytedance.sdk.a.a.f fVarF = cVar.g.f();
                com.bytedance.sdk.a.a.f fVar = cVar.h;
                Integer num = d.b.get(fVarF);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else if (com.bytedance.sdk.a.b.a.c.a(d.a[length - 1].h, fVar)) {
                        length2 = length;
                    } else if (com.bytedance.sdk.a.b.a.c.a(d.a[length].h, fVar)) {
                        length2 = length;
                        length++;
                    } else {
                        length2 = length;
                        length = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int length3 = this.c.length;
                    for (int i3 = this.d + 1; i3 < length3; i3++) {
                        if (com.bytedance.sdk.a.b.a.c.a(this.c[i3].g, fVarF)) {
                            if (com.bytedance.sdk.a.b.a.c.a(this.c[i3].h, fVar)) {
                                length = d.a.length + (i3 - this.d);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i3 - this.d) + d.a.length;
                            }
                        }
                    }
                }
                if (length != -1) {
                    a(length, 127, 128);
                } else if (length2 == -1) {
                    this.g.i(64);
                    a(fVarF);
                    a(fVar);
                    a(cVar);
                } else if (fVarF.a(c.a) && !c.f.equals(fVarF)) {
                    a(length2, 15, 0);
                    a(fVar);
                } else {
                    a(length2, 63, 64);
                    a(fVar);
                    a(cVar);
                }
            }
        }

        void a(int i, int i2, int i3) {
            if (i < i2) {
                this.g.i(i | i3);
                return;
            }
            this.g.i(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.g.i(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.g.i(i4);
        }

        void a(com.bytedance.sdk.a.a.f fVar) throws IOException {
            if (this.h && k.a().a(fVar) < fVar.g()) {
                com.bytedance.sdk.a.a.c cVar = new com.bytedance.sdk.a.a.c();
                k.a().a(fVar, cVar);
                com.bytedance.sdk.a.a.f fVarN = cVar.n();
                a(fVarN.g(), 127, 128);
                this.g.a(fVarN);
                return;
            }
            a(fVar.g(), 127, 0);
            this.g.a(fVar);
        }

        void a(int i) {
            this.a = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.b;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.i = Math.min(this.i, iMin);
            }
            this.j = true;
            this.b = iMin;
            b();
        }

        private void b() {
            int i = this.b;
            int i2 = this.f;
            if (i < i2) {
                if (i == 0) {
                    a();
                } else {
                    b(i2 - i);
                }
            }
        }
    }

    static com.bytedance.sdk.a.a.f a(com.bytedance.sdk.a.a.f fVar) throws IOException {
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            byte bA = fVar.a(i);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.a());
            }
        }
        return fVar;
    }
}
