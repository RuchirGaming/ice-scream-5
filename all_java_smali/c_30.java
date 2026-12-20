package com.bytedance.sdk.a.b.a.a;

import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.r;
import com.bytedance.sdk.a.b.y;
import com.google.common.net.HttpHeaders;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheStrategy.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class c {
    public final y a;
    public final aa b;

    c(y yVar, aa aaVar) {
        this.a = yVar;
        this.b = aaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.k().d() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.bytedance.sdk.a.b.aa r3, com.bytedance.sdk.a.b.y r4) {
        /*
            int r0 = r3.c()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.a(r0)
            if (r0 != 0) goto L5a
            com.bytedance.sdk.a.b.d r0 = r3.k()
            int r0 = r0.c()
            r1 = -1
            if (r0 != r1) goto L5a
            com.bytedance.sdk.a.b.d r0 = r3.k()
            boolean r0 = r0.e()
            if (r0 != 0) goto L5a
            com.bytedance.sdk.a.b.d r0 = r3.k()
            boolean r0 = r0.d()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.bytedance.sdk.a.b.d r3 = r3.k()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            com.bytedance.sdk.a.b.d r3 = r4.f()
            boolean r3 = r3.b()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.a.b.a.a.c.a(com.bytedance.sdk.a.b.aa, com.bytedance.sdk.a.b.y):boolean");
    }

    /* JADX INFO: compiled from: CacheStrategy.java */
    public static class a {
        final long a;
        final y b;
        final aa c;
        private Date d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, y yVar, aa aaVar) {
            this.l = -1;
            this.a = j;
            this.b = yVar;
            this.c = aaVar;
            if (aaVar != null) {
                this.i = aaVar.l();
                this.j = aaVar.m();
                r rVarG = aaVar.g();
                int iA = rVarG.a();
                for (int i = 0; i < iA; i++) {
                    String strA = rVarG.a(i);
                    String strB = rVarG.b(i);
                    if ("Date".equalsIgnoreCase(strA)) {
                        this.d = com.bytedance.sdk.a.b.a.c.d.a(strB);
                        this.e = strB;
                    } else if ("Expires".equalsIgnoreCase(strA)) {
                        this.h = com.bytedance.sdk.a.b.a.c.d.a(strB);
                    } else if ("Last-Modified".equalsIgnoreCase(strA)) {
                        this.f = com.bytedance.sdk.a.b.a.c.d.a(strB);
                        this.g = strB;
                    } else if ("ETag".equalsIgnoreCase(strA)) {
                        this.k = strB;
                    } else if (HttpHeaders.AGE.equalsIgnoreCase(strA)) {
                        this.l = com.bytedance.sdk.a.b.a.c.e.b(strB, -1);
                    }
                }
            }
        }

        public c a() {
            c cVarB = b();
            return (cVarB.a == null || !this.b.f().i()) ? cVarB : new c(null, null);
        }

        private c b() {
            if (this.c == null) {
                return new c(this.b, null);
            }
            if (this.b.g() && this.c.f() == null) {
                return new c(this.b, null);
            }
            if (!c.a(this.c, this.b)) {
                return new c(this.b, null);
            }
            com.bytedance.sdk.a.b.d dVarF = this.b.f();
            if (dVarF.a() || a(this.b)) {
                return new c(this.b, null);
            }
            com.bytedance.sdk.a.b.d dVarK = this.c.k();
            if (dVarK.j()) {
                return new c(null, this.c);
            }
            long jD = d();
            long jC = c();
            if (dVarF.c() != -1) {
                jC = Math.min(jC, TimeUnit.SECONDS.toMillis(dVarF.c()));
            }
            long millis = 0;
            long millis2 = dVarF.h() != -1 ? TimeUnit.SECONDS.toMillis(dVarF.h()) : 0L;
            if (!dVarK.f() && dVarF.g() != -1) {
                millis = TimeUnit.SECONDS.toMillis(dVarF.g());
            }
            if (!dVarK.a()) {
                long j = millis2 + jD;
                if (j < millis + jC) {
                    aa.a aVarI = this.c.i();
                    if (j >= jC) {
                        aVarI.a(HttpHeaders.WARNING, "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jD > 86400000 && e()) {
                        aVarI.a(HttpHeaders.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarI.a());
                }
            }
            String str = this.k;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f != null) {
                str = this.g;
            } else if (this.d != null) {
                str = this.e;
            } else {
                return new c(this.b, null);
            }
            r.a aVarC = this.b.c().c();
            com.bytedance.sdk.a.b.a.a.a.a(aVarC, str2, str);
            return new c(this.b.e().a(aVarC.a()).d(), this.c);
        }

        private long c() {
            com.bytedance.sdk.a.b.d dVarK = this.c.k();
            if (dVarK.c() != -1) {
                return TimeUnit.SECONDS.toMillis(dVarK.c());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f == null || this.c.a().a().k() != null) {
                return 0L;
            }
            Date date2 = this.d;
            long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private long d() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            if (this.l != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(this.l));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.a - j);
        }

        private boolean e() {
            return this.c.k().c() == -1 && this.h == null;
        }

        private static boolean a(y yVar) {
            return (yVar.a("If-Modified-Since") == null && yVar.a("If-None-Match") == null) ? false : true;
        }
    }
}
